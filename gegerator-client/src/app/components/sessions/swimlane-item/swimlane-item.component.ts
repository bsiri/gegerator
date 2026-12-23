import { ChangeDetectionStrategy, Component, ElementRef, EventEmitter, Input, Output, ViewChild } from '@angular/core';
import { ContextMenuRecipient } from 'src/app/directives/context-menu.directive';
import { PlannableEvent } from 'src/app/models/plannable.model';
import { SESSION_DAY_BOUNDARIES } from '../session-day-boundaries.model';
import { NgClass, NgStyle } from '@angular/common';
import { MatButton } from '@angular/material/button';
import { MatIcon } from '@angular/material/icon';
import { TimePipe } from '../../../pipes/time.pipe';


/**
 * Kind of CSS rendering for the content
 * of that swimlane element. They are listed 
 * here by order of extravaganza.
 */

export type SwItemContentRendering = "disabled" | "normal" | "green" | "very-green" | "outstanding"


/**
 * Kind of CSS rendering for the border
 * of that swimlane element. They are listed 
 * here by order of extravaganza.
 */

export type SwItemBorderRendering = "disabled" | "normal" | "salient" | "outstanding"


/*
  Abstract class for PlannedMovieSessionComponent and OtherActivityComponent.
  Its main job is to compute its dimensions and position within its swimlane, 
  based on the start time and duration of the Plannable it represents.
*/
@Component({
    changeDetection: ChangeDetectionStrategy.OnPush,
    selector: 'app-swimlane-item',
    templateUrl: './swimlane-item.component.html',
    styleUrls: ['./swimlane-item.component.scss'],
    imports: [NgClass, NgStyle, MatButton, MatIcon, TimePipe]
})
export class SwimlaneItemComponent implements ContextMenuRecipient{

  @ViewChild('_container') private _container!: ElementRef

  /**
   * The item to plan, which must be a PlannableEvent
   */
  @Input() item!: PlannableEvent


  /**
   * How the item needs to style its content.
   */
  @Input() contentRendering : SwItemContentRendering = "normal"

  /**
   * How the item needs to style its border.
   */
  @Input() borderRendering : SwItemBorderRendering = "normal"
  

  /**
   * Requests the model objet to be updated. 
   * It is triggered when the component is doubleclicked.
   */
  @Output() requestUpdate = new EventEmitter()
  
  /**
   * Requests the model object to be deleted.
   * It is triggered when the small delete button 
   * has been clicked.
   */
  @Output() requestDelete = new EventEmitter()

  /**
   * Requests that a context menu of some sort 
   * to be opened. Triggered when 
   * right clicking on the component.
   * 
   * Note : the original right-click event will 
   * also be neutralized.
   */
  @Output() requestContextMenu = new EventEmitter()

  /**
   * Computed properties, used to determine the final rendering.
   *
   * They must be computed from the current item each time, and not once and for all
   * in ngOnInit: when an event is edited this component is reused with a new item
   * (see 'track session.id' in the template of SessionSectionComponent).
   */
  get heightInPixel(): string{
    const {startTime, endTime} = this.item
    return `${SESSION_DAY_BOUNDARIES.timeDifferenceInPixel(startTime, endTime)}px`
  }

  get topPosInPixel(): string{
    return `${SESSION_DAY_BOUNDARIES.offsetFromDayStartInPixel(this.item.startTime)}px`
  }

  extraClasses(): string[]{
    return [
      `content-${this.contentRendering}`,
      `border-${this.borderRendering}`
    ]
  }

  public get location(): DOMRect {
    return this._container.nativeElement.getBoundingClientRect()
  }


  emitRequestContextMenu(){
    this.requestContextMenu.emit()
    // kill the event propagation; 
    // stopPropagation() and stopImmediatePropagation() wont work
    return false
  }

}
