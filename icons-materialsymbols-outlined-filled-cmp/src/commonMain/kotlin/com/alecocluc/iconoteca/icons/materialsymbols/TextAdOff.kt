package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextAdOff: ImageVector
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
                moveTo(210f, 670f)
                lineTo(584f, 670f)
                lineTo(524f, 610f)
                lineTo(210f, 610f)
                lineTo(210f, 670f)
                close()
                moveTo(210f, 510f)
                lineTo(424f, 510f)
                lineTo(364f, 450f)
                lineTo(210f, 450f)
                lineTo(210f, 510f)
                close()
                moveTo(210f, 350f)
                lineTo(264f, 350f)
                lineTo(204f, 290f)
                lineTo(210f, 290f)
                lineTo(210f, 350f)
                close()
                moveTo(813f, 899f)
                lineTo(714f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(134f, 220f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(865f, 779f)
                lineTo(596f, 510f)
                lineTo(750f, 510f)
                lineTo(750f, 450f)
                lineTo(536f, 450f)
                lineTo(436f, 350f)
                lineTo(588f, 350f)
                lineTo(588f, 290f)
                lineTo(376f, 290f)
                lineTo(246f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 751f, 876f, 761f)
                quadTo(872f, 771f, 865f, 779f)
                close()
            }
        }.build()
        return _TextAdOff!!
    }

@Suppress("ObjectPropertyName")
private var _TextAdOff: ImageVector? = null
