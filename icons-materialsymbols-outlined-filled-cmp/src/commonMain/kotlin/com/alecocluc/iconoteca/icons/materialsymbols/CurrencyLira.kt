package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CurrencyLira: ImageVector
    get() {
        if (_CurrencyLira != null) {
            return _CurrencyLira!!
        }
        _CurrencyLira = ImageVector.Builder(
            name = "CurrencyLira",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 840f)
                lineTo(370f, 616f)
                lineTo(240f, 697f)
                lineTo(240f, 626f)
                lineTo(370f, 545f)
                lineTo(370f, 427f)
                lineTo(240f, 508f)
                lineTo(240f, 438f)
                lineTo(370f, 356f)
                lineTo(370f, 120f)
                lineTo(430f, 120f)
                lineTo(430f, 318f)
                lineTo(600f, 212f)
                lineTo(600f, 282f)
                lineTo(430f, 389f)
                lineTo(430f, 507f)
                lineTo(600f, 401f)
                lineTo(600f, 471f)
                lineTo(430f, 578f)
                lineTo(430f, 780f)
                lineTo(449f, 780f)
                quadTo(538f, 780f, 598f, 722.5f)
                quadTo(658f, 665f, 660f, 580f)
                lineTo(720f, 580f)
                quadTo(718f, 691f, 640f, 765.5f)
                quadTo(562f, 840f, 450f, 840f)
                lineTo(370f, 840f)
                close()
            }
        }.build()
        return _CurrencyLira!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyLira: ImageVector? = null
