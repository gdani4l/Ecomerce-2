import { Component, inject, OnInit, PLATFORM_ID, ChangeDetectorRef } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { UbigeoService, Ubicacion } from '../../services/ubigeo/ubigeo.service';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  selector: 'app-registro-vendedor',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, Navbar],
  templateUrl: './registro-vendedor.html',
  styleUrls: ['./registro-vendedor.css'],
})
export class RegistroVendedorComponent implements OnInit {
  private fb = inject(FormBuilder);
  public router = inject(Router);
  private http = inject(HttpClient);
  private platformId = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);
  private ubigeoService = inject(UbigeoService);

  formRegistro!: FormGroup;
  idUsuario!: number;
  mensajeError: string = '';
  mensajeExito: string = '';

  departamentos: Ubicacion[] = [];
  provincias: Ubicacion[] = [];
  distritos: Ubicacion[] = [];

  buscandoRuc: boolean = false;
  mensajeRuc: string = '';

  ngOnInit(): void {
    this.departamentos = this.ubigeoService.getDepartamentos();

    this.formRegistro = this.fb.group({
      nombreTienda: ['', [Validators.required]],
      tipoDocumento: ['DNI', [Validators.required]],
      numeroDocumento: ['', [Validators.required, Validators.pattern('^[0-9]{8,11}$')]],
      departamento: ['', [Validators.required]],
      provincia: [{ value: '', disabled: true }, [Validators.required]],
      distrito: [{ value: '', disabled: true }, [Validators.required]],
    });

    this.formRegistro.get('tipoDocumento')!.valueChanges.subscribe((tipo: string) => {
      this.onTipoDocumentoChange(tipo);
    });

    this.formRegistro.get('departamento')!.valueChanges.subscribe((nombreDepto: string) => {
      this.onDepartamentoChange(nombreDepto);
    });

    this.formRegistro.get('provincia')!.valueChanges.subscribe((nombreProv: string) => {
      this.onProvinciaChange(nombreProv);
    });

    if (isPlatformBrowser(this.platformId)) {
      const sesion = localStorage.getItem('usuario_sesion');
      if (sesion) {
        const datos = JSON.parse(sesion);
        this.idUsuario = datos.idUsuario;
        this.cargarDatosPerfil();
      } else {
        this.router.navigate(['/login']);
      }
    }
  }

  private cargarDatosPerfil(): void {
    this.http.get<any>(`http://localhost:8080/api/perfil/usuario/${this.idUsuario}`).subscribe({
      next: (perfil: any) => {
        const tipoDoc = perfil.tipoDocumento || 'DNI';

        this.formRegistro.patchValue({
          tipoDocumento: tipoDoc,
          numeroDocumento: perfil.numeroDocumento || '',
        }, { emitEvent: false });

        this.onTipoDocumentoChange(tipoDoc);

        if (perfil.departamento) {
          this.formRegistro.patchValue({ departamento: perfil.departamento }, { emitEvent: false });
          const codDepto = this.ubigeoService.buscarCodigoDepartamento(perfil.departamento);
          if (codDepto) {
            this.provincias = this.ubigeoService.getProvincias(codDepto);
            this.formRegistro.get('provincia')!.enable({ emitEvent: false });

            if (perfil.provincia) {
              this.formRegistro.patchValue({ provincia: perfil.provincia }, { emitEvent: false });
              const codProv = this.ubigeoService.buscarCodigoProvincia(codDepto, perfil.provincia);
              if (codProv) {
                this.distritos = this.ubigeoService.getDistritos(codProv);
                this.formRegistro.get('distrito')!.enable({ emitEvent: false });

                if (perfil.distrito) {
                  this.formRegistro.patchValue({ distrito: perfil.distrito }, { emitEvent: false });
                }
              }
            }
          }
        }

        this.cdr.markForCheck();
      },
    });
  }

  onTipoDocumentoChange(tipo: string): void {
    const nombreTienda = this.formRegistro.get('nombreTienda')!;
    if (tipo === 'RUC') {
      nombreTienda.setValue('', { emitEvent: false });
      this.mensajeRuc = '';
    } else {
      this.mensajeRuc = '';
    }
    this.cdr.markForCheck();
  }

  esRuc(): boolean {
    return this.formRegistro.get('tipoDocumento')?.value === 'RUC';
  }

  onDepartamentoChange(nombreDepto: string): void {
    const codigo = this.ubigeoService.buscarCodigoDepartamento(nombreDepto);
    this.provincias = codigo ? this.ubigeoService.getProvincias(codigo) : [];
    this.distritos = [];

    const provCtrl = this.formRegistro.get('provincia')!;
    const distCtrl = this.formRegistro.get('distrito')!;

    provCtrl.setValue('', { emitEvent: false });
    distCtrl.setValue('', { emitEvent: false });

    if (this.provincias.length > 0) {
      provCtrl.enable({ emitEvent: false });
    } else {
      provCtrl.disable({ emitEvent: false });
    }
    distCtrl.disable({ emitEvent: false });

    this.cdr.markForCheck();
  }

  onProvinciaChange(nombreProv: string): void {
    const nombreDepto = this.formRegistro.get('departamento')?.value;
    const codDepto = this.ubigeoService.buscarCodigoDepartamento(nombreDepto);
    const codProv = this.ubigeoService.buscarCodigoProvincia(codDepto, nombreProv);
    this.distritos = codProv ? this.ubigeoService.getDistritos(codProv) : [];

    const distCtrl = this.formRegistro.get('distrito')!;
    distCtrl.setValue('', { emitEvent: false });
    if (this.distritos.length > 0) {
      distCtrl.enable({ emitEvent: false });
    } else {
      distCtrl.disable({ emitEvent: false });
    }

    this.cdr.markForCheck();
  }

  buscarRuc(): void {
    if (!this.esRuc()) return;
    const ruc = (this.formRegistro.get('numeroDocumento')?.value || '').trim();
    if (!/^\d{11}$/.test(ruc)) {
      this.mensajeRuc = 'El RUC debe tener exactamente 11 dígitos numéricos';
      this.cdr.markForCheck();
      return;
    }

    this.buscandoRuc = true;
    this.mensajeRuc = '';
    this.cdr.markForCheck();

    this.http.post<any>('http://localhost:8080/api/consulta/ruc', { ruc }).subscribe({
      next: (res) => {
        const data = res?.data;
        if (data?.nombre_o_razon_social) {
          this.formRegistro.patchValue({ nombreTienda: data.nombre_o_razon_social });
          this.mensajeRuc = 'RUC encontrado: ' + (data.estado || 'verificado');
        } else {
          this.mensajeRuc = 'La respuesta no incluye el nombre de la empresa';
        }
        this.buscandoRuc = false;
        this.cdr.markForCheck();
      },
      error: (err) => {
        this.mensajeRuc = err?.error?.error || 'No se pudo consultar el RUC';
        this.buscandoRuc = false;
        this.cdr.markForCheck();
      },
    });
  }

  registrar(): void {
    if (this.formRegistro.invalid) {
      this.formRegistro.markAllAsTouched();
      return;
    }

    const payload = {
      idUsuario: this.idUsuario,
      ...this.formRegistro.getRawValue(),
    };

    this.http.post('http://localhost:8080/api/vendedores/registrar', payload).subscribe({
      next: () => {
        this.mensajeExito = 'Registro completado de forma exitosa';
        this.mensajeError = '';

        const irAInicio = () => {
          setTimeout(() => {
            this.router.navigate(['/inicio']).then(() => {
              window.location.reload();
            });
          }, 1500);
        };

        if (isPlatformBrowser(this.platformId)) {
          this.http.post<any>('http://localhost:8080/api/auth/refresh', {}).subscribe({
            next: (res) => {
              localStorage.setItem('token', res.token);
              localStorage.setItem('usuario_sesion', JSON.stringify(res.usuario));
              irAInicio();
            },
            error: () => {
              const sesion = localStorage.getItem('usuario_sesion');
              if (sesion) {
                const datos = JSON.parse(sesion);
                if (!datos.roles) datos.roles = [];
                if (!datos.roles.includes('VENDEDOR')) datos.roles.push('VENDEDOR');
                localStorage.setItem('usuario_sesion', JSON.stringify(datos));
              }
              irAInicio();
            }
          });
        } else {
          irAInicio();
        }
        this.cdr.markForCheck();
      },
      error: (err: any) => {
        this.mensajeError = err.error?.error || err.error || 'Ocurrió un error al procesar el registro del vendedor.';
        this.mensajeExito = '';
        this.cdr.markForCheck();
      },
    });
  }

  cancelar(): void {
    this.router.navigate(['/inicio']);
  }
}
