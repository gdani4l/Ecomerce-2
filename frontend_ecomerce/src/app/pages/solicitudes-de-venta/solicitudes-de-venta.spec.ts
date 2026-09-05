import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SolicitudesDeVenta } from './solicitudes-de-venta';

describe('SolicitudesDeVenta', () => {
  let component: SolicitudesDeVenta;
  let fixture: ComponentFixture<SolicitudesDeVenta>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SolicitudesDeVenta],
    }).compileComponents();

    fixture = TestBed.createComponent(SolicitudesDeVenta);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
