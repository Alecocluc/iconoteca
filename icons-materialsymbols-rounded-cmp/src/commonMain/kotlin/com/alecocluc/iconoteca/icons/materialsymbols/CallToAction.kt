package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CallToAction: ImageVector
    get() {
        if (_CallToAction != null) {
            return _CallToAction!!
        }
        _CallToAction = ImageVector.Builder(
            name = "CallToAction",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(289f, 686f)
                lineTo(672f, 686f)
                quadTo(693.67f, 686f, 708.83f, 670.56f)
                quadTo(724f, 655.12f, 724f, 633.06f)
                quadTo(724f, 611f, 708.83f, 596f)
                quadTo(693.67f, 581f, 672f, 581f)
                lineTo(288f, 581f)
                quadTo(266.33f, 581f, 251.17f, 596.24f)
                quadTo(236f, 611.47f, 236f, 633.24f)
                quadTo(236f, 655f, 251.46f, 670.5f)
                quadTo(266.92f, 686f, 289f, 686f)
                close()
            }
        }.build()
        return _CallToAction!!
    }

@Suppress("ObjectPropertyName")
private var _CallToAction: ImageVector? = null
