package com.restapi.rest.controller.impl;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.restapi.rest.controller.IEntityController;
import com.restapi.rest.dto.DtoEntity;
import com.restapi.rest.dto.DtoEntityIU;
import com.restapi.rest.services.IEntityService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/rest/api/Entity")
@Tag(name = "Mükellef Management")
public class EntityControllerImpl implements IEntityController {

    @Autowired
    private IEntityService entityService;

    @Operation(
            description = "Post endpoint into the Mükellef List",
            summary = "Save an entry into the Mükellef List",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200"
                    ),
                    @ApiResponse(
                            description = "Bad Request",
                            responseCode = "400",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Authorized",
                            responseCode = "401",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Forbidden",
                            responseCode = "403",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Found",
                            responseCode = "404",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Method Not Available",
                            responseCode = "405",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Internal Server Error",
                            responseCode = "500",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Service Unavailable",
                            responseCode = "503",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    )
            }
    )
    @PostMapping(path = "/save")
    @Override
    public DtoEntity saveEntity(@RequestBody @Valid DtoEntityIU dtoEntityIU) {
        return entityService.saveEntity(dtoEntityIU);
    }

    @Operation(
            description = "Get endpoint for the Mükellef List",
            summary = "Get the Mükellef List",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200"
                    ),
                    @ApiResponse(
                            description = "Bad Request",
                            responseCode = "400",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Authorized",
                            responseCode = "401",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Forbidden",
                            responseCode = "403",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Found",
                            responseCode = "404",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Method Not Available",
                            responseCode = "405",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Internal Server Error",
                            responseCode = "500",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Service Unavailable",
                            responseCode = "503",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    )
            }
    )
    @GetMapping(path = "/list")
    @Override
    public List<DtoEntity> getEntityList() {
        return entityService.getEntityList();
    }

    @Operation(
            description = "Get endpoint for a specific entry in the Mükellef List",
            summary = "Get a Mükellef by ID from the list",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200"
                    ),
                    @ApiResponse(
                            description = "Bad Request",
                            responseCode = "400",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Authorized",
                            responseCode = "401",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Forbidden",
                            responseCode = "403",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Found",
                            responseCode = "404",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Method Not Available",
                            responseCode = "405",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Internal Server Error",
                            responseCode = "500",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Service Unavailable",
                            responseCode = "503",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    )
            }
    )
    @GetMapping(path = "/{id}")
    @Override
    public DtoEntity getEntityById(@PathVariable(name = "id") Integer id) {
        return entityService.getEntityById(id);
    }

    @Operation(
            description = "Get endpoint for a specific entry in the Mükellef List",
            summary = "Get a Mükellef by the first name or last name from the list",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200"
                    ),
                    @ApiResponse(
                            description = "Bad Request",
                            responseCode = "400",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Authorized",
                            responseCode = "401",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Forbidden",
                            responseCode = "403",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Found",
                            responseCode = "404",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Method Not Available",
                            responseCode = "405",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Internal Server Error",
                            responseCode = "500",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Service Unavailable",
                            responseCode = "503",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    )
            }
    )
    @GetMapping(path = "/with-params")
    @Override
    public List<DtoEntity> getEntityWithParams(@RequestParam(name = "firstName", required = false) String firstName,
                                               @RequestParam(name = "lastName", required = false) String lastName) {
        return entityService.getEntityWithParams(firstName, lastName);
    }

    @Operation(
            description = "Delete endpoint for the Mükellef List",
            summary = "Delete an entry from the Mükellef list",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200"
                    ),
                    @ApiResponse(
                            description = "Bad Request",
                            responseCode = "400",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Authorized",
                            responseCode = "401",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Forbidden",
                            responseCode = "403",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Found",
                            responseCode = "404",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Method Not Available",
                            responseCode = "405",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Internal Server Error",
                            responseCode = "500",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Service Unavailable",
                            responseCode = "503",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    )
            }
    )
    @DeleteMapping(path = "/delete/{id}")
    @Override
    public void deleteEntityById(@PathVariable(name = "id") Integer id) {
        entityService.deleteEntityById(id);
    }

    @Operation(
            description = "Put endpoint for the Mükellef List",
            summary = "Update an entry in the Mükellef List",
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200"
                    ),
                    @ApiResponse(
                            description = "Bad Request",
                            responseCode = "400",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Authorized",
                            responseCode = "401",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Forbidden",
                            responseCode = "403",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Not Found",
                            responseCode = "404",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Method Not Available",
                            responseCode = "405",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Internal Server Error",
                            responseCode = "500",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    ),
                    @ApiResponse(
                            description = "Service Unavailable",
                            responseCode = "503",
                            content = @Content(
                                    schema = @Schema(hidden = true)
                            )
                    )
            }
    )
    @PutMapping(path = "/update/{id}")
    @Override
    public DtoEntity updateEntity(@PathVariable(name = "id") Integer id,
                                      @RequestBody @Valid DtoEntityIU dtoEntityIU) {
        return entityService.updateEntity(id, dtoEntityIU);
    }

}
