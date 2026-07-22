package com.codewithsudha.blog.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ResourceNotFoundException extends RuntimeException {

    String resourceName;
    String fieldName;
    long fieldValue;

    public ResourceNotFoundException(String resourceName, String fieldName, long fieldValue){

        super(String.format("%s not found with %s : %s", resourceName, fieldName, fieldValue)); //super calls parent class constructor
        this.resourceName = resourceName;  //this here refers to the current class instance
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;

    }

}
