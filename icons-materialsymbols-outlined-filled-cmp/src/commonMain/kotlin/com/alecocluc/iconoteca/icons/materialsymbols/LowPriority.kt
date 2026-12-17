package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LowPriority: ImageVector
    get() {
        if (_LowPriority != null) {
            return _LowPriority!!
        }
        _LowPriority = ImageVector.Builder(
            name = "LowPriority",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 466f)
                quadTo(140f, 554f, 202.5f, 612.5f)
                quadTo(265f, 671f, 352f, 671f)
                lineTo(286f, 603f)
                lineTo(328f, 561f)
                lineTo(464f, 700f)
                lineTo(325f, 840f)
                lineTo(283f, 798f)
                lineTo(347f, 731f)
                quadTo(237f, 731f, 158.5f, 654.5f)
                quadTo(80f, 578f, 80f, 466f)
                quadTo(80f, 357f, 154.5f, 278.5f)
                quadTo(229f, 200f, 336f, 200f)
                lineTo(488f, 200f)
                lineTo(488f, 260f)
                lineTo(336f, 260f)
                quadTo(254f, 260f, 197f, 320.5f)
                quadTo(140f, 381f, 140f, 466f)
                close()
                moveTo(572f, 731f)
                lineTo(572f, 671f)
                lineTo(880f, 671f)
                lineTo(880f, 731f)
                lineTo(572f, 731f)
                close()
                moveTo(572f, 496f)
                lineTo(572f, 435f)
                lineTo(880f, 435f)
                lineTo(880f, 496f)
                lineTo(572f, 496f)
                close()
                moveTo(548f, 260f)
                lineTo(548f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 260f)
                lineTo(548f, 260f)
                close()
            }
        }.build()
        return _LowPriority!!
    }

@Suppress("ObjectPropertyName")
private var _LowPriority: ImageVector? = null
