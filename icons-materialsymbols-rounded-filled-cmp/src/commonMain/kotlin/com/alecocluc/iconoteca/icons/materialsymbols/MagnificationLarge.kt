package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MagnificationLarge: ImageVector
    get() {
        if (_MagnificationLarge != null) {
            return _MagnificationLarge!!
        }
        _MagnificationLarge = ImageVector.Builder(
            name = "MagnificationLarge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 592f)
                lineTo(645f, 592f)
                quadTo(658f, 592f, 666.5f, 583.5f)
                quadTo(675f, 575f, 675f, 562f)
                lineTo(675f, 304f)
                quadTo(675f, 291f, 666.5f, 282.5f)
                quadTo(658f, 274f, 645f, 274f)
                lineTo(224f, 274f)
                quadTo(211f, 274f, 202.5f, 282.5f)
                quadTo(194f, 291f, 194f, 304f)
                lineTo(194f, 562f)
                quadTo(194f, 575f, 202.5f, 583.5f)
                quadTo(211f, 592f, 224f, 592f)
                close()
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
            }
        }.build()
        return _MagnificationLarge!!
    }

@Suppress("ObjectPropertyName")
private var _MagnificationLarge: ImageVector? = null
