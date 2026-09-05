import { Injectable } from '@angular/core';
import { ubigeoINEI } from 'peru-utils';

export interface Ubicacion {
  code: string;
  name: string;
}

@Injectable({ providedIn: 'root' })
export class UbigeoService {

  getDepartamentos(): Ubicacion[] {
    return ubigeoINEI.getDepartments() as Ubicacion[];
  }

  getProvincias(codigoDepartamento: string): Ubicacion[] {
    if (!codigoDepartamento) return [];
    return ubigeoINEI.getProvince(codigoDepartamento) as Ubicacion[];
  }

  getDistritos(codigoProvincia: string): Ubicacion[] {
    if (!codigoProvincia) return [];
    return ubigeoINEI.getDistrict(codigoProvincia) as Ubicacion[];
  }

  buscarCodigoDepartamento(nombre: string | null | undefined): string | null {
    if (!nombre) return null;
    const limpio = nombre.trim().toLowerCase();
    const encontrado = this.getDepartamentos().find(
      (d) => d.name.toLowerCase() === limpio
    );
    return encontrado ? encontrado.code : null;
  }

  buscarCodigoProvincia(codigoDepto: string | null, nombre: string | null | undefined): string | null {
    if (!nombre || !codigoDepto) return null;
    const limpio = nombre.trim().toLowerCase();
    const encontrado = this.getProvincias(codigoDepto).find(
      (p) => p.name.toLowerCase() === limpio
    );
    return encontrado ? encontrado.code : null;
  }
}
