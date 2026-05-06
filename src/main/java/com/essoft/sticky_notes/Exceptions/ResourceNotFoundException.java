package com.essoft.sticky_notes.Exceptions;

/**
 * @author Enrique Sime
 */
public class ResourceNotFoundException extends RuntimeException{
   public ResourceNotFoundException(String message){
       super(message);
   }
}

