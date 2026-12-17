package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FireCheck: ImageVector
    get() {
        if (_FireCheck != null) {
            return _FireCheck!!
        }
        _FireCheck = ImageVector.Builder(
            name = "FireCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(662f, 795f)
                lineTo(837f, 620f)
                lineTo(880f, 662f)
                lineTo(662f, 880f)
                lineTo(532f, 750f)
                lineTo(574f, 707f)
                lineTo(662f, 795f)
                close()
                moveTo(160f, 520f)
                quadTo(160f, 392f, 246f, 273.5f)
                quadTo(332f, 155f, 480f, 80f)
                lineTo(480f, 212f)
                quadTo(480f, 246f, 503.5f, 269f)
                quadTo(527f, 292f, 561f, 292f)
                quadTo(579f, 292f, 594.5f, 284.5f)
                quadTo(610f, 277f, 622f, 262f)
                lineTo(640f, 240f)
                quadTo(724f, 288f, 767.5f, 381.5f)
                quadTo(811f, 475f, 796f, 576f)
                lineTo(662f, 710f)
                lineTo(573f, 622f)
                lineTo(448f, 750f)
                lineTo(535f, 835f)
                quadTo(521f, 837f, 507.5f, 838.5f)
                quadTo(494f, 840f, 480f, 840f)
                quadTo(346f, 840f, 253f, 747f)
                quadTo(160f, 654f, 160f, 520f)
                close()
            }
        }.build()
        return _FireCheck!!
    }

@Suppress("ObjectPropertyName")
private var _FireCheck: ImageVector? = null
