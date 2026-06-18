package ru.unicredit.callbackadapter.api.callback.v4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Schema(description = "Дополнительная информация по СЦР Клиента-ЮЛ")
public record AgreementData(
        @Schema(
                description = "Номер договора СЦР Клиента-ЮЛ",
                example = "2394400667"
        )
        @Size(min = 10, max = 10)
        String agreementNumber,

        @Schema(
                description = "Дата договора СЦР Клиента-ЮЛ",
                example = "2024-07-09"
        )
        @NotNull
        LocalDate agreementDate,

        @Schema(
                description = "Номер Счета ЦР",
                example = "13347678922234567900"
        )
        @NotBlank
        String dcAccountNumber
) {
}
