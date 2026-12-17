package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DoorFront: ImageVector
    get() {
        if (_DoorFront != null) {
            return _DoorFront!!
        }
        _DoorFront = ImageVector.Builder(
            name = "DoorFront",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(840f, 840f)
                lineTo(840f, 780f)
                lineTo(760f, 780f)
                lineTo(760f, 120f)
                lineTo(200f, 120f)
                lineTo(200f, 780f)
                lineTo(120f, 780f)
                lineTo(120f, 840f)
                close()
                moveTo(543f, 501f)
                quadTo(533f, 491f, 533f, 477f)
                quadTo(533f, 463f, 543f, 453f)
                quadTo(553f, 443f, 567f, 443f)
                quadTo(581f, 443f, 591f, 453f)
                quadTo(601f, 463f, 601f, 477f)
                quadTo(601f, 491f, 591f, 501f)
                quadTo(581f, 511f, 567f, 511f)
                quadTo(553f, 511f, 543f, 501f)
                close()
            }
        }.build()
        return _DoorFront!!
    }

@Suppress("ObjectPropertyName")
private var _DoorFront: ImageVector? = null
