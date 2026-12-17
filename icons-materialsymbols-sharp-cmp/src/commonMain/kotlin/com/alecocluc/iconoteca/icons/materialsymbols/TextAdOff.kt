package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TextAdOff: ImageVector
    get() {
        if (_TextAdOff != null) {
            return _TextAdOff!!
        }
        _TextAdOff = ImageVector.Builder(
            name = "TextAdOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 734f)
                lineTo(820f, 220f)
                lineTo(306f, 220f)
                lineTo(246f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 794f)
                lineTo(820f, 734f)
                close()
                moveTo(397f, 483f)
                close()
                moveTo(563f, 477f)
                close()
                moveTo(813f, 899f)
                lineTo(714f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(210f, 670f)
                lineTo(210f, 610f)
                lineTo(610f, 610f)
                lineTo(670f, 670f)
                lineTo(210f, 670f)
                close()
                moveTo(210f, 510f)
                lineTo(210f, 450f)
                lineTo(450f, 450f)
                lineTo(510f, 510f)
                lineTo(210f, 510f)
                close()
                moveTo(210f, 350f)
                lineTo(210f, 290f)
                lineTo(290f, 290f)
                lineTo(350f, 350f)
                lineTo(210f, 350f)
                close()
                moveTo(596f, 510f)
                lineTo(750f, 510f)
                lineTo(750f, 450f)
                lineTo(536f, 450f)
                lineTo(596f, 510f)
                close()
                moveTo(436f, 350f)
                lineTo(588f, 350f)
                lineTo(588f, 290f)
                lineTo(376f, 290f)
                lineTo(436f, 350f)
                close()
            }
        }.build()
        return _TextAdOff!!
    }

@Suppress("ObjectPropertyName")
private var _TextAdOff: ImageVector? = null
