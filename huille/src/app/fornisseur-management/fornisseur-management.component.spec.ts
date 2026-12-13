import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FornisseurManagementComponent } from './fornisseur-management.component';

describe('FornisseurManagementComponent', () => {
  let component: FornisseurManagementComponent;
  let fixture: ComponentFixture<FornisseurManagementComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [FornisseurManagementComponent]
    });
    fixture = TestBed.createComponent(FornisseurManagementComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
