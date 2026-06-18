package ru.unicredit.callbackadapter.api.callback.v4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.UUID;
import ru.unicredit.callbackadapter.api.callback.v4.dto.album.DocumentAlbumVersion;

@Schema(description = "Данные callback на получение документов (КА-конвертов) Клиента-ЮЛ ПлЦР")
public record OrganisationDocumentResponse(
        @Schema(
                description = "Идентификатор операции на ПлЦР (значение из тега ЭС <MsgHdr/OprId>)",
                example = "5bd3ce0a-2bc1-4176-bdcc-a007bd8bef2f"
        )
        @NotNull
        UUID operationId,

        @Schema(
                description = "Дата и время исполнения распоряжения",
                example = "2024-10-11T18:00:30.000Z"
        )
        OffsetDateTime settlementDateTime,

        @Schema(
                description = "Идентификатор для сопоставления",
                example = "756d9f6e-1f46-49b9-bb5c-ab5582f846c8"
        )
        UUID correlationId,

        @Schema(
                description = "Идентификатор Клиента-ЮЛ на ПлЦР",
                example = "g.ru.cbrdc.prt.prg.e9cb5015-575f-4aff-9e18-ffaa9b419f08"
        )
        @NotNull
        String participantId,

        @Schema(
                description = "Идентификатор СЦР Клиента-ЮЛ на ПлЦР",
                example = "g.ru.cbrdc.wlt.clt.178f4988-ca4e-4016-9b6f-6781b13ce1b8"
        )
        @NotNull
        String participantWalletId,

        @Schema(
                description = "Идентификатор Клиента-ЮЛ в Банке",
                example = "4-a5t25nm"
        )
        @NotNull
        String organisationId,

        @Schema(description = "Номер версии альбома ЭС ПлЦР")
        @NotNull
        DocumentAlbumVersion albumVersion,

        @Schema(description = "Ответный КА-конверт, содержащий зашифрованное ЭС от ПлЦР и закодированный в Base64")
        @NotNull
        String cbdcMessage,

        @Schema(description = "Ответный КА-конверт, содержащий незашифрованное ЭС от ПлЦР и закодированный в Base64")
        String decryptedCbdcMessage,

        @Schema(
                description = "Дата и время создания ЭС на ПлЦР из тега <MsgHdr/CreDt>",
                example = "2025-02-14T15:59:56.665Z"
        )
        @NotNull
        OffsetDateTime messageCreationDateTime,

        @Schema(description = "Дополнительные параметры")
        HashMap<String, String> additionalParameters
) {
}
