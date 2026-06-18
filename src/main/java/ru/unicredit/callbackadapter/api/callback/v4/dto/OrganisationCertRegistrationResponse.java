package ru.unicredit.callbackadapter.api.callback.v4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import ru.unicredit.callbackadapter.api.callback.v4.dto.album.OrganizationCertRegistrationAlbumVersion;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.UUID;

@Schema(description = "Данные callback на привязку СКПЭП к СЦР Клиента-ЮЛ")
public record OrganisationCertRegistrationResponse(
        @Schema(
                description = "Идентификатор операции на ПлЦР (значение из тега ЭС <MsgHdr/OprId>)",
                example = "5bd3ce0a-2bc1-4176-bdcc-a007bd8bef2f"
        )
        @NotNull
        UUID operationId,

        @Schema(
                description = "Идентификатор для сопоставления",
                example = "756d9f6e-1f46-49b9-bb5c-ab5582f846c8"
        )
        @NotNull
        UUID correlationId,

        @Schema(
                description = "Идентификатор Клиента-ЮЛ на ПлЦР",
                example = "g.ru.cbrdc.prt.org.e9cb5015-575f-4aff-9e18-ffaa9b419f08"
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

        @Schema(
                description = """
                        Номер версии альбома ЭС ПлЦР, по которому отправляется callback \
                        (версия альбома в каждом ЭС согласно документации ЦБ):

                        * 2024.03 - Версия альбома 2024.03
                        """,
                example = "2024.03"
        )
        @NotNull
        OrganizationCertRegistrationAlbumVersion albumVersion,

        @Schema(
                description = "Статус Клиента-ЮЛ: Registered - Субъект ПлЦР \"Зарегистрирован\", "
                        + "Processed - Субъект ПлЦР \"В процессе регистрации\""
        )
        @NotNull
        OrganisationStatus organisationStatus,

        @Schema(description = "Статус СЦР Клиента-ЮЛ")
        @NotNull
        WalletStatus walletStatus,

        @Schema(description = "Дополнительная информация по СЦР Клиента-ЮЛ")
        @Valid
        @NotNull
        AgreementData agreementData,

        @Schema(
                description = "Дополнительная информация от ПлЦР",
                example = "Цифровой рубль превыше всего"
        )
        String additionalInfo,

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
