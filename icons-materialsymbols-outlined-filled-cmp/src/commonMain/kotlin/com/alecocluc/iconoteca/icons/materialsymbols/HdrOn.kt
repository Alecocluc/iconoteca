package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HdrOn: ImageVector
    get() {
        if (_HdrOn != null) {
            return _HdrOn!!
        }
        _HdrOn = ImageVector.Builder(
            name = "HdrOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(636f, 600f)
                lineTo(636f, 360f)
                lineTo(791f, 360f)
                quadTo(814f, 360f, 827f, 373f)
                quadTo(840f, 386f, 840f, 409f)
                lineTo(840f, 470f)
                quadTo(840f, 487f, 829f, 499f)
                quadTo(818f, 511f, 801f, 513f)
                lineTo(836f, 600f)
                lineTo(787f, 600f)
                lineTo(756f, 519f)
                lineTo(684f, 519f)
                lineTo(684f, 600f)
                lineTo(636f, 600f)
                close()
                moveTo(684f, 471f)
                lineTo(792f, 471f)
                lineTo(792f, 408f)
                lineTo(684f, 408f)
                lineTo(684f, 471f)
                close()
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(168f, 360f)
                lineTo(168f, 449f)
                lineTo(276f, 449f)
                lineTo(276f, 360f)
                lineTo(324f, 360f)
                lineTo(324f, 600f)
                lineTo(276f, 600f)
                lineTo(276f, 497f)
                lineTo(168f, 497f)
                lineTo(168f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(378f, 600f)
                lineTo(378f, 360f)
                lineTo(533f, 360f)
                quadTo(556f, 360f, 569f, 373f)
                quadTo(582f, 386f, 582f, 409f)
                lineTo(582f, 551f)
                quadTo(582f, 574f, 569f, 587f)
                quadTo(556f, 600f, 533f, 600f)
                lineTo(378f, 600f)
                close()
                moveTo(426f, 552f)
                lineTo(534f, 552f)
                lineTo(534f, 408f)
                lineTo(426f, 408f)
                lineTo(426f, 552f)
                close()
            }
        }.build()
        return _HdrOn!!
    }

@Suppress("ObjectPropertyName")
private var _HdrOn: ImageVector? = null
