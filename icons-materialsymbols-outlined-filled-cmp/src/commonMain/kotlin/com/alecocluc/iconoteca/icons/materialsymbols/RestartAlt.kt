package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RestartAlt: ImageVector
    get() {
        if (_RestartAlt != null) {
            return _RestartAlt!!
        }
        _RestartAlt = ImageVector.Builder(
            name = "RestartAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 838f)
                quadTo(328f, 828f, 244f, 737f)
                quadTo(160f, 646f, 160f, 521f)
                quadTo(160f, 444f, 195.5f, 376f)
                quadTo(231f, 308f, 295f, 265f)
                lineTo(338f, 308f)
                quadTo(282f, 341f, 251f, 398.5f)
                quadTo(220f, 456f, 220f, 521f)
                quadTo(220f, 621f, 286f, 694f)
                quadTo(352f, 767f, 451f, 778f)
                lineTo(451f, 838f)
                close()
                moveTo(511f, 838f)
                lineTo(511f, 778f)
                quadTo(611f, 766f, 676f, 693.5f)
                quadTo(741f, 621f, 741f, 521f)
                quadTo(741f, 412f, 665.5f, 336.5f)
                quadTo(590f, 261f, 481f, 261f)
                lineTo(461f, 261f)
                lineTo(521f, 321f)
                lineTo(478f, 364f)
                lineTo(345f, 231f)
                lineTo(478f, 98f)
                lineTo(521f, 141f)
                lineTo(461f, 201f)
                lineTo(481f, 201f)
                quadTo(615f, 201f, 708f, 294.5f)
                quadTo(801f, 388f, 801f, 521f)
                quadTo(801f, 646f, 717.5f, 737f)
                quadTo(634f, 828f, 511f, 838f)
                close()
            }
        }.build()
        return _RestartAlt!!
    }

@Suppress("ObjectPropertyName")
private var _RestartAlt: ImageVector? = null
