package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Forward: ImageVector
    get() {
        if (_Forward != null) {
            return _Forward!!
        }
        _Forward = ImageVector.Builder(
            name = "Forward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(644f, 672f)
                lineTo(601f, 629f)
                lineTo(794f, 436f)
                lineTo(601f, 243f)
                lineTo(644f, 200f)
                lineTo(880f, 436f)
                lineTo(644f, 672f)
                close()
                moveTo(81f, 760f)
                lineTo(81f, 604f)
                quadTo(81f, 519f, 137.5f, 462.5f)
                quadTo(194f, 406f, 279f, 406f)
                lineTo(584f, 406f)
                lineTo(421f, 243f)
                lineTo(464f, 200f)
                lineTo(700f, 436f)
                lineTo(464f, 672f)
                lineTo(421f, 629f)
                lineTo(584f, 466f)
                lineTo(279f, 466f)
                quadTo(219f, 466f, 180f, 505f)
                quadTo(141f, 544f, 141f, 604f)
                lineTo(141f, 760f)
                lineTo(81f, 760f)
                close()
            }
        }.build()
        return _Forward!!
    }

@Suppress("ObjectPropertyName")
private var _Forward: ImageVector? = null
