package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DoorFront: ImageVector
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
                lineTo(120f, 780f)
                lineTo(200f, 780f)
                lineTo(200f, 180f)
                quadTo(200f, 156f, 218f, 138f)
                quadTo(236f, 120f, 260f, 120f)
                lineTo(700f, 120f)
                quadTo(724f, 120f, 742f, 138f)
                quadTo(760f, 156f, 760f, 180f)
                lineTo(760f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(700f, 780f)
                lineTo(700f, 180f)
                lineTo(260f, 180f)
                lineTo(260f, 780f)
                lineTo(700f, 780f)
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
