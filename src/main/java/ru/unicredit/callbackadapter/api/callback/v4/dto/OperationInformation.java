package ru.unicredit.callbackadapter.api.callback.v4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Информация об операции, представляемая в формате \"ключ\" - \"значение\"")
public record OperationInformation(
        @Schema(
                description = "Код передаваемого реквизита",
                example = "A222"
        )
        @NotNull
        String key,

        @Schema(
                description = "Название передаваемого реквизита",
                example = "Тип операции"
        )
        @NotNull
        String itemName,

        @Schema(
                description = "Значение передаваемого реквизита",
                example = "перевод"
        )
        @NotNull
        String value
) {
}
