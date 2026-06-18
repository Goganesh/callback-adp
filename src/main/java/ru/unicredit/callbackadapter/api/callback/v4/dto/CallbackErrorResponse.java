package ru.unicredit.callbackadapter.api.callback.v4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import ru.unicredit.callbackadapter.api.callback.v4.dto.album.ErrorAlbumVersion;
import ru.unicredit.callbackadapter.entity.CallbackType;

@Schema(description = "Данные callback на ошибки в процессах Клиента-ЮЛ")
public record CallbackErrorResponse(
        @Schema(
                description = "Идентификатор операции на ПлЦР (значение из тега ЭС <MsgHdr/OprId>). "
                        + "Может отсутствовать, если ошибка произошла ещё до отправления ЭС в ПлЦР",
                example = "5bd3ce0a-2bc1-4176-bdcc-a007bd8bef2f"
        )
        UUID operationId,

        @Schema(
                description = "Идентификатор для сопоставления",
                example = "756d9f6e-1f46-49b9-bb5c-ab5582f846c8"
        )
        @NotNull
        UUID correlationId,

        @Schema(description = "Тип callback, в процессе которого произошла ошибка")
        @NotNull
        CallbackType callbackType,

        @Schema(
                description = "Код ошибки ПЦР-Коннект, которая позволит идентифицировать конкретную проблему",
                example = "12"
        )
        @NotNull
        String code,

        @Schema(
                description = "Код ошибки ПлЦР, может быть null, если ошибка была выявлена не на ПлЦР",
                example = "I999"
        )
        String pcrCode,

        @Schema(
                description = "Описание ошибки",
                example = "Ошибка при обработке ЭС"
        )
        @NotNull
        String message,

        @Schema(
                description = """
                        Номер версии альбома ЭС ПлЦР, по которому отправляется callback \
                        (версия альбома в каждом ЭС согласно документации ЦБ)
                        """,
                example = "2024.03"
        )
        ErrorAlbumVersion albumVersion,

        @Schema(
                description = "Информация о неиспользованном лимите или установленном лимите",
                example = "1000.00"
        )
        String limitInformation,

        @Schema(description = "Информация об операции, представляемая в формате \"ключ\" - \"значение\"")
        List<@Valid OperationInformation> operationInformationKv,

        @Schema(
                description = "Дата и время создания ЭС на ПлЦР из тега <MsgHdr/CreDt>",
                example = "2025-02-14T15:59:56.665Z"
        )
        OffsetDateTime messageCreationDateTime,

        @Schema(description = "Дополнительные параметры")
        HashMap<String, String> additionalParameters
) {
}
