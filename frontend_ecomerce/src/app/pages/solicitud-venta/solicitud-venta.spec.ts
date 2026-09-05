import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SolicitudVenta } from './solicitud-venta';

describe('SolicitudVenta', () => {
  let component: SolicitudVenta;
  let fixture: ComponentFixture<SolicitudVenta>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SolicitudVenta],
    }).compileComponents();

    fixture = TestBed.createComponent(SolicitudVenta);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
