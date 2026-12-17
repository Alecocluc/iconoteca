package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CurrencyYen: ImageVector
    get() {
        if (_CurrencyYen != null) {
            return _CurrencyYen!!
        }
        _CurrencyYen = ImageVector.Builder(
            name = "CurrencyYen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 840f)
                lineTo(450f, 690f)
                lineTo(240f, 690f)
                lineTo(240f, 630f)
                lineTo(450f, 630f)
                lineTo(450f, 530f)
                lineTo(240f, 530f)
                lineTo(240f, 470f)
                lineTo(421f, 470f)
                lineTo(200f, 120f)
                lineTo(271f, 120f)
                lineTo(480f, 451f)
                lineTo(689f, 120f)
                lineTo(760f, 120f)
                lineTo(539f, 470f)
                lineTo(720f, 470f)
                lineTo(720f, 530f)
                lineTo(510f, 530f)
                lineTo(510f, 630f)
                lineTo(720f, 630f)
                lineTo(720f, 690f)
                lineTo(510f, 690f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
            }
        }.build()
        return _CurrencyYen!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyYen: ImageVector? = null
