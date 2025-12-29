package com.maverick.tasks.Task3_1.advices;

import com.maverick.tasks.Task3_1.exceptions.ProfessorNotFoundException;
import com.maverick.tasks.Task3_1.exceptions.StudentNotFoundException;
import com.maverick.tasks.Task3_1.exceptions.SubjectNotFoundException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // professor not found exception
    @ExceptionHandler(ProfessorNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleProfessorNotFoundException(ProfessorNotFoundException e)
    {
        ApiError error = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .exception(e.getClass().getSimpleName())
                .message(e.getMessage())
                .build();
        return errorResponse(error);
    }

    // student not found exception
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleStudentNotFoundException(StudentNotFoundException e)
    {
        ApiError error = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .exception(e.getClass().getSimpleName())
                .message(e.getMessage())
                .build();
        return errorResponse(error);
    }
    // subject not found exception
    @ExceptionHandler(SubjectNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleSubjectNotFoundException(SubjectNotFoundException e)
    {
        ApiError error = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .exception(e.getClass().getSimpleName())
                .message(e.getMessage())
                .build();
        return errorResponse(error);
    }


    // internal server error
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleInternalServerException(Exception e)
    {
        ApiError error = ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .exception(e.getClass().getSimpleName())
                .message(e.getMessage())
                .build();
        return errorResponse(error);
    }
    // method argument not valid exception
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){

        List<String> errors = e.getBindingResult()
                .getAllErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        ApiError error = ApiError.builder()
                .status(HttpStatus.BAD_REQUEST)
                .exception(e.getClass().getSimpleName())
                .message("Invalid inputs check the inputs once again")
                .subErrors(errors)
                .build();
        return errorResponse(error);
    }

     private ResponseEntity<ApiResponse<?>> errorResponse(ApiError error)
     {
        return new ResponseEntity<>(new ApiResponse<>(error),error.getStatus());
     }


}
