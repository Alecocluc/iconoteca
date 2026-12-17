package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CurrencyYuan: ImageVector
    get() {
        if (_CurrencyYuan != null) {
            return _CurrencyYuan!!
        }
        _CurrencyYuan = ImageVector.Builder(
            name = "CurrencyYuan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 840f)
                lineTo(450f, 568f)
                lineTo(240f, 568f)
                lineTo(240f, 508f)
                lineTo(447f, 508f)
                lineTo(200f, 120f)
                lineTo(271f, 120f)
                lineTo(480f, 449f)
                lineTo(689f, 120f)
                lineTo(760f, 120f)
                lineTo(513f, 508f)
                lineTo(720f, 508f)
                lineTo(720f, 568f)
                lineTo(510f, 568f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
            }
        }.build()
        return _CurrencyYuan!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyYuan: ImageVector? = null
