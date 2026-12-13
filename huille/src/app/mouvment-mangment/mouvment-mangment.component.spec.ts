import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MouvmentMangmentComponent } from './mouvment-mangment.component';

describe('MouvmentMangmentComponent', () => {
  let component: MouvmentMangmentComponent;
  let fixture: ComponentFixture<MouvmentMangmentComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [MouvmentMangmentComponent]
    });
    fixture = TestBed.createComponent(MouvmentMangmentComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
