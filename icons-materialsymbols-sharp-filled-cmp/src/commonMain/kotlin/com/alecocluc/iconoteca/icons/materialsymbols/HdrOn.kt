package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HdrOn: ImageVector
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
                lineTo(818f, 360f)
                lineTo(840f, 382f)
                lineTo(840f, 490f)
                lineTo(818f, 513f)
                lineTo(801f, 513f)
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
                lineTo(560f, 360f)
                lineTo(582f, 382f)
                lineTo(582f, 577f)
                lineTo(560f, 600f)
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
