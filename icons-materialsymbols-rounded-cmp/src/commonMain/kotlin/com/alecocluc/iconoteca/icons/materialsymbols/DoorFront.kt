package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DoorFront: ImageVector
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
                quadTo(137.25f, 840f, 128.63f, 831.32f)
                quadTo(120f, 822.65f, 120f, 809.82f)
                quadTo(120f, 797f, 128.63f, 788.5f)
                quadTo(137.25f, 780f, 150f, 780f)
                lineTo(200f, 780f)
                lineTo(200f, 180f)
                quadTo(200f, 156f, 218f, 138f)
                quadTo(236f, 120f, 260f, 120f)
                lineTo(700f, 120f)
                quadTo(724f, 120f, 742f, 138f)
                quadTo(760f, 156f, 760f, 180f)
                lineTo(760f, 780f)
                lineTo(810f, 780f)
                quadTo(822.75f, 780f, 831.38f, 788.68f)
                quadTo(840f, 797.35f, 840f, 810.18f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(260f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 180f)
                lineTo(260f, 180f)
                lineTo(260f, 780f)
                close()
                moveTo(567f, 511f)
                quadTo(581.45f, 511f, 591.22f, 501.23f)
                quadTo(601f, 491.45f, 601f, 477f)
                quadTo(601f, 462.55f, 591.22f, 452.77f)
                quadTo(581.45f, 443f, 567f, 443f)
                quadTo(552.55f, 443f, 542.78f, 452.77f)
                quadTo(533f, 462.55f, 533f, 477f)
                quadTo(533f, 491.45f, 542.78f, 501.23f)
                quadTo(552.55f, 511f, 567f, 511f)
                close()
                moveTo(260f, 180f)
                lineTo(260f, 780f)
                lineTo(260f, 180f)
                close()
            }
        }.build()
        return _DoorFront!!
    }

@Suppress("ObjectPropertyName")
private var _DoorFront: ImageVector? = null
