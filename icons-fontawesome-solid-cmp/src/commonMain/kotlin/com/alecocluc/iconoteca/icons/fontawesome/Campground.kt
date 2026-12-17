package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Campground: ImageVector
    get() {
        if (_Campground != null) {
            return _Campground!!
        }
        _Campground = ImageVector.Builder(
            name = "Campground",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(344.8f, 52.3f)
                curveToRelative(11.2f, -13.7f, 9.2f, -33.8f, -4.5f, -45f)
                reflectiveCurveToRelative(-33.8f, -9.2f, -45f, 4.5f)
                lineToRelative(-39.2f, 48f)
                lineToRelative(-39.2f, -48f)
                curveTo(205.6f, -1.9f, 185.4f, -4f, 171.7f, 7.2f)
                reflectiveCurveToRelative(-15.7f, 31.4f, -4.5f, 45f)
                lineToRelative(47.4f, 58f)
                lineToRelative(-202f, 246.9f)
                curveTo(4.5f, 367.1f, 0f, 379.6f, 0f, 392.6f)
                lineTo(0f, 432f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(416f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -39.4f)
                curveToRelative(0f, -12.9f, -4.5f, -25.5f, -12.7f, -35.5f)
                lineToRelative(-202f, -246.9f)
                lineToRelative(47.4f, -58f)
                close()
                moveTo(256f, 288f)
                lineToRelative(112f, 128f)
                lineToRelative(-224f, 0f)
                lineToRelative(112f, -128f)
                close()
            }
        }.build()
        return _Campground!!
    }

@Suppress("ObjectPropertyName")
private var _Campground: ImageVector? = null
