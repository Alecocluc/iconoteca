package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DeleteLeft: ImageVector
    get() {
        if (_DeleteLeft != null) {
            return _DeleteLeft!!
        }
        _DeleteLeft = ImageVector.Builder(
            name = "DeleteLeft",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(576f, 128f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(205.3f, 64f)
                curveToRelative(-17f, 0f, -33.3f, 6.7f, -45.3f, 18.7f)
                lineTo(9.4f, 233.4f)
                curveToRelative(-6f, 6f, -9.4f, 14.1f, -9.4f, 22.6f)
                reflectiveCurveToRelative(3.4f, 16.6f, 9.4f, 22.6f)
                lineTo(160f, 429.3f)
                curveToRelative(12f, 12f, 28.3f, 18.7f, 45.3f, 18.7f)
                lineTo(512f, 448f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                close()
                moveTo(284.1f, 188.1f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(33.9f, 33.9f)
                lineToRelative(33.9f, -33.9f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-33.9f, 33.9f)
                lineToRelative(33.9f, 33.9f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-33.9f, -33.9f)
                lineToRelative(-33.9f, 33.9f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(33.9f, -33.9f)
                lineToRelative(-33.9f, -33.9f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                close()
            }
        }.build()
        return _DeleteLeft!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteLeft: ImageVector? = null
