package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Reply: ImageVector
    get() {
        if (_Reply != null) {
            return _Reply!!
        }
        _Reply = ImageVector.Builder(
            name = "Reply",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 466f)
                lineTo(378f, 608f)
                quadTo(387f, 617f, 386.5f, 629f)
                quadTo(386f, 641f, 377f, 650f)
                quadTo(368f, 659f, 355.5f, 659f)
                quadTo(343f, 659f, 334f, 650f)
                lineTo(141f, 457f)
                quadTo(132f, 448f, 132f, 436f)
                quadTo(132f, 424f, 141f, 415f)
                lineTo(335f, 221f)
                quadTo(344f, 212f, 356.5f, 212f)
                quadTo(369f, 212f, 378f, 221f)
                quadTo(387f, 230f, 387f, 242.5f)
                quadTo(387f, 255f, 378f, 264f)
                lineTo(236f, 406f)
                lineTo(642f, 406f)
                quadTo(727f, 406f, 783.5f, 462.5f)
                quadTo(840f, 519f, 840f, 604f)
                lineTo(840f, 730f)
                quadTo(840f, 743f, 831.5f, 751.5f)
                quadTo(823f, 760f, 810f, 760f)
                quadTo(797f, 760f, 788.5f, 751.5f)
                quadTo(780f, 743f, 780f, 730f)
                lineTo(780f, 604f)
                quadTo(780f, 544f, 741f, 505f)
                quadTo(702f, 466f, 642f, 466f)
                lineTo(236f, 466f)
                close()
            }
        }.build()
        return _Reply!!
    }

@Suppress("ObjectPropertyName")
private var _Reply: ImageVector? = null
