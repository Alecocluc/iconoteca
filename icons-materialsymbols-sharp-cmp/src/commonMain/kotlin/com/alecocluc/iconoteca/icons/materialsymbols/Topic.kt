package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Topic: ImageVector
    get() {
        if (_Topic != null) {
            return _Topic!!
        }
        _Topic = ImageVector.Builder(
            name = "Topic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(250f, 620f)
                lineTo(550f, 620f)
                lineTo(550f, 560f)
                lineTo(250f, 560f)
                lineTo(250f, 620f)
                close()
                moveTo(250f, 460f)
                lineTo(710f, 460f)
                lineTo(710f, 400f)
                lineTo(250f, 400f)
                lineTo(250f, 460f)
                close()
            }
        }.build()
        return _Topic!!
    }

@Suppress("ObjectPropertyName")
private var _Topic: ImageVector? = null
