package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DoorFront: ImageVector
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
                moveTo(150f, 840f)
                quadTo(137f, 840f, 128.5f, 831.5f)
                quadTo(120f, 823f, 120f, 810f)
                quadTo(120f, 797f, 128.5f, 788.5f)
                quadTo(137f, 780f, 150f, 780f)
                lineTo(200f, 780f)
                lineTo(200f, 180f)
                quadTo(200f, 156f, 218f, 138f)
                quadTo(236f, 120f, 260f, 120f)
                lineTo(700f, 120f)
                quadTo(724f, 120f, 742f, 138f)
                quadTo(760f, 156f, 760f, 180f)
                lineTo(760f, 780f)
                lineTo(810f, 780f)
                quadTo(823f, 780f, 831.5f, 788.5f)
                quadTo(840f, 797f, 840f, 810f)
                quadTo(840f, 823f, 831.5f, 831.5f)
                quadTo(823f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(591f, 501f)
                quadTo(601f, 491f, 601f, 477f)
                quadTo(601f, 463f, 591f, 453f)
                quadTo(581f, 443f, 567f, 443f)
                quadTo(553f, 443f, 543f, 453f)
                quadTo(533f, 463f, 533f, 477f)
                quadTo(533f, 491f, 543f, 501f)
                quadTo(553f, 511f, 567f, 511f)
                quadTo(581f, 511f, 591f, 501f)
                close()
            }
        }.build()
        return _DoorFront!!
    }

@Suppress("ObjectPropertyName")
private var _DoorFront: ImageVector? = null
