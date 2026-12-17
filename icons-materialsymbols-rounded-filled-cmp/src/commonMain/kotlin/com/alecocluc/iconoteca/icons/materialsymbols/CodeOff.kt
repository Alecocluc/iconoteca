package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CodeOff: ImageVector
    get() {
        if (_CodeOff != null) {
            return _CodeOff!!
        }
        _CodeOff = ImageVector.Builder(
            name = "CodeOff",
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
                quadTo(351f, 663f, 351f, 675f)
                quadTo(351f, 687f, 342f, 696f)
                quadTo(333f, 705f, 320.5f, 705f)
                quadTo(308f, 705f, 299f, 696f)
                lineTo(101f, 499f)
                quadTo(96f, 494f, 94f, 489f)
                quadTo(92f, 484f, 92f, 478f)
                quadTo(92f, 472f, 94f, 467f)
                quadTo(96f, 462f, 101f, 457f)
                lineTo(236f, 322f)
                lineTo(82f, 168f)
                quadTo(73f, 159f, 73f, 146.5f)
                quadTo(73f, 134f, 82f, 125f)
                quadTo(91f, 116f, 103.5f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 835f, 877f)
                quadTo(826f, 886f, 813.5f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                lineTo(279f, 365f)
                lineTo(166f, 478f)
                close()
                moveTo(692f, 592.5f)
                quadTo(692f, 580f, 701f, 571f)
                lineTo(794f, 478f)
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
                lineTo(743f, 615f)
                quadTo(734f, 624f, 722f, 623.5f)
                quadTo(710f, 623f, 701f, 614f)
                quadTo(692f, 605f, 692f, 592.5f)
                close()
            }
        }.build()
        return _CodeOff!!
    }

@Suppress("ObjectPropertyName")
private var _CodeOff: ImageVector? = null
