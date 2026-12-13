import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CommandeMangmentComponent } from './commande-mangment.component';

describe('CommandeMangmentComponent', () => {
  let component: CommandeMangmentComponent;
  let fixture: ComponentFixture<CommandeMangmentComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [CommandeMangmentComponent]
    });
    fixture = TestBed.createComponent(CommandeMangmentComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
