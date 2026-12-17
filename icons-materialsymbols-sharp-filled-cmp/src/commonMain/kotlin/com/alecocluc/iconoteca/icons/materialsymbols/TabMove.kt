package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TabMove: ImageVector
    get() {
        if (_TabMove != null) {
            return _TabMove!!
        }
        _TabMove = ImageVector.Builder(
            name = "TabMove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 598f)
                lineTo(180f, 598f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 237f)
                lineTo(180f, 237f)
                lineTo(180f, 418f)
                lineTo(120f, 418f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(460f, 674f)
                lineTo(418f, 632f)
                lineTo(511f, 538f)
                lineTo(120f, 538f)
                lineTo(120f, 478f)
                lineTo(511f, 478f)
                lineTo(418f, 384f)
                lineTo(460f, 342f)
                lineTo(626f, 508f)
                lineTo(460f, 674f)
                close()
            }
        }.build()
        return _TabMove!!
    }

@Suppress("ObjectPropertyName")
private var _TabMove: ImageVector? = null
