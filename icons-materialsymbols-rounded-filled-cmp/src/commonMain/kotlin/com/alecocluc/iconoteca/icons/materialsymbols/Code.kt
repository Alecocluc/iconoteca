package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Code: ImageVector
    get() {
        if (_Code != null) {
            return _Code!!
        }
        _Code = ImageVector.Builder(
            name = "Code",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166f, 478f)
                lineTo(342f, 654f)
                quadTo(351f, 663f, 350.5f, 675f)
                quadTo(350f, 687f, 341f, 696f)
                quadTo(332f, 705f, 319.5f, 705f)
                quadTo(307f, 705f, 298f, 696f)
                lineTo(101f, 499f)
                quadTo(96f, 494f, 94f, 489f)
                quadTo(92f, 484f, 92f, 478f)
                quadTo(92f, 472f, 94f, 467f)
                quadTo(96f, 462f, 101f, 457f)
                lineTo(301f, 257f)
                quadTo(310f, 248f, 322.5f, 248f)
                quadTo(335f, 248f, 344f, 257f)
                quadTo(353f, 266f, 353f, 278.5f)
                quadTo(353f, 291f, 344f, 300f)
                lineTo(166f, 478f)
                close()
                moveTo(794f, 478f)
                lineTo(618f, 302f)
                quadTo(609f, 293f, 609.5f, 281f)
                quadTo(610f, 269f, 619f, 260f)
                quadTo(628f, 251f, 640.5f, 251f)
                quadTo(653f, 251f, 662f, 260f)
                lineTo(859f, 457f)
                quadTo(864f, 462f, 866f, 467f)
                quadTo(868f, 472f, 868f, 478f)
                quadTo(868f, 484f, 866f, 489f)
                quadTo(864f, 494f, 859f, 499f)
                lineTo(659f, 699f)
                quadTo(650f, 708f, 638f, 707.5f)
                quadTo(626f, 707f, 617f, 698f)
                quadTo(608f, 689f, 608f, 676.5f)
                quadTo(608f, 664f, 617f, 655f)
                lineTo(794f, 478f)
                close()
            }
        }.build()
        return _Code!!
    }

@Suppress("ObjectPropertyName")
private var _Code: ImageVector? = null
