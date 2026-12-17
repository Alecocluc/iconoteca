package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Gif: ImageVector
    get() {
        if (_Gif != null) {
            return _Gif!!
        }
        _Gif = ImageVector.Builder(
            name = "Gif",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(468f, 600f)
                lineTo(468f, 360f)
                lineTo(516f, 360f)
                lineTo(516f, 600f)
                lineTo(468f, 600f)
                close()
                moveTo(234f, 600f)
                quadTo(218.7f, 600f, 209.35f, 590.5f)
                quadTo(200f, 581f, 200f, 566f)
                lineTo(200f, 394f)
                quadTo(200f, 379f, 209.35f, 369.5f)
                quadTo(218.7f, 360f, 234f, 360f)
                lineTo(358f, 360f)
                quadTo(373.3f, 360f, 382.65f, 369.5f)
                quadTo(392f, 379f, 392f, 394f)
                lineTo(392f, 408f)
                lineTo(248f, 408f)
                lineTo(248f, 552f)
                lineTo(344f, 552f)
                lineTo(344f, 480f)
                lineTo(392f, 480f)
                lineTo(392f, 566f)
                quadTo(392f, 581f, 382.65f, 590.5f)
                quadTo(373.3f, 600f, 358f, 600f)
                lineTo(234f, 600f)
                close()
                moveTo(588f, 600f)
                lineTo(588f, 360f)
                lineTo(760f, 360f)
                lineTo(760f, 408f)
                lineTo(636f, 408f)
                lineTo(636f, 468f)
                lineTo(717f, 468f)
                lineTo(717f, 516f)
                lineTo(636f, 516f)
                lineTo(636f, 600f)
                lineTo(588f, 600f)
                close()
            }
        }.build()
        return _Gif!!
    }

@Suppress("ObjectPropertyName")
private var _Gif: ImageVector? = null
