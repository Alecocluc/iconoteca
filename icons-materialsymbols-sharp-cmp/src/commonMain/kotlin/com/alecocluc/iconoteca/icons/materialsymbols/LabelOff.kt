package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LabelOff: ImageVector
    get() {
        if (_LabelOff != null) {
            return _LabelOff!!
        }
        _LabelOff = ImageVector.Builder(
            name = "LabelOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(747f, 660f)
                lineTo(704f, 617f)
                lineTo(806f, 480f)
                lineTo(611f, 220f)
                lineTo(307f, 220f)
                lineTo(247f, 160f)
                lineTo(641f, 160f)
                lineTo(881f, 480f)
                lineTo(747f, 660f)
                close()
                moveTo(140f, 740f)
                lineTo(629f, 740f)
                lineTo(140f, 251f)
                lineTo(140f, 740f)
                close()
                moveTo(867f, 978f)
                lineTo(685f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 191f)
                lineTo(-14f, 97f)
                lineTo(29f, 55f)
                lineTo(910f, 936f)
                lineTo(867f, 978f)
                close()
                moveTo(557f, 418f)
                close()
                moveTo(385f, 495f)
                close()
            }
        }.build()
        return _LabelOff!!
    }

@Suppress("ObjectPropertyName")
private var _LabelOff: ImageVector? = null
