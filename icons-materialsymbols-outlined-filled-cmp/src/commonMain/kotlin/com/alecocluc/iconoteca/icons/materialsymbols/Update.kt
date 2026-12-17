package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Update: ImageVector
    get() {
        if (_Update != null) {
            return _Update!!
        }
        _Update = ImageVector.Builder(
            name = "Update",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(483f, 840f)
                quadTo(408f, 840f, 342f, 811.5f)
                quadTo(276f, 783f, 226.5f, 734f)
                quadTo(177f, 685f, 148.5f, 619f)
                quadTo(120f, 553f, 120f, 478f)
                quadTo(120f, 403f, 148.5f, 338f)
                quadTo(177f, 273f, 226.5f, 224.5f)
                quadTo(276f, 176f, 342f, 148f)
                quadTo(408f, 120f, 483f, 120f)
                quadTo(563f, 120f, 634.5f, 155f)
                quadTo(706f, 190f, 758f, 251f)
                lineTo(758f, 145f)
                lineTo(818f, 145f)
                lineTo(818f, 353f)
                lineTo(609f, 353f)
                lineTo(609f, 293f)
                lineTo(714f, 293f)
                quadTo(670f, 242f, 610.5f, 211f)
                quadTo(551f, 180f, 483f, 180f)
                quadTo(358f, 180f, 269f, 265.5f)
                quadTo(180f, 351f, 180f, 475f)
                quadTo(180f, 602f, 268f, 691f)
                quadTo(356f, 780f, 483f, 780f)
                quadTo(608f, 780f, 694f, 692f)
                quadTo(780f, 604f, 780f, 479f)
                lineTo(840f, 479f)
                quadTo(840f, 629f, 736f, 734.5f)
                quadTo(632f, 840f, 483f, 840f)
                close()
                moveTo(605f, 643f)
                lineTo(451f, 491f)
                lineTo(451f, 277f)
                lineTo(511f, 277f)
                lineTo(511f, 466f)
                lineTo(648f, 600f)
                lineTo(605f, 643f)
                close()
            }
        }.build()
        return _Update!!
    }

@Suppress("ObjectPropertyName")
private var _Update: ImageVector? = null
