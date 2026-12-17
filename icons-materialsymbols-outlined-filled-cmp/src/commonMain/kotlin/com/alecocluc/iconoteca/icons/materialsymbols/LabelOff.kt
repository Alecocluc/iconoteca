package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LabelOff: ImageVector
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
                lineTo(247f, 160f)
                lineTo(611f, 160f)
                quadTo(625f, 160f, 638f, 166.5f)
                quadTo(651f, 173f, 659f, 184f)
                lineTo(881f, 480f)
                lineTo(747f, 660f)
                close()
                moveTo(867f, 978f)
                lineTo(660f, 776f)
                quadTo(652f, 787f, 639f, 793.5f)
                quadTo(626f, 800f, 612f, 800f)
                lineTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 213f, 81.5f, 207f)
                quadTo(83f, 201f, 85f, 196f)
                lineTo(-14f, 97f)
                lineTo(29f, 55f)
                lineTo(910f, 936f)
                lineTo(867f, 978f)
                close()
            }
        }.build()
        return _LabelOff!!
    }

@Suppress("ObjectPropertyName")
private var _LabelOff: ImageVector? = null
