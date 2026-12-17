package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UpRightFromSquare: ImageVector
    get() {
        if (_UpRightFromSquare != null) {
            return _UpRightFromSquare!!
        }
        _UpRightFromSquare = ImageVector.Builder(
            name = "UpRightFromSquare",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290.4f, 19.8f)
                curveTo(295.4f, 7.8f, 307.1f, 0f, 320f, 0f)
                lineTo(480f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 12.9f, -7.8f, 24.6f, -19.8f, 29.6f)
                reflectiveCurveToRelative(-25.7f, 2.2f, -34.9f, -6.9f)
                lineTo(400f, 157.3f)
                lineTo(246.6f, 310.6f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineTo(354.7f, 112f)
                lineTo(297.4f, 54.6f)
                curveToRelative(-9.2f, -9.2f, -11.9f, -22.9f, -6.9f, -34.9f)
                close()
                moveTo(0f, 176f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                lineToRelative(80f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-80f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(256f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                lineTo(80f, 512f)
                curveToRelative(-44.2f, 0f, -80f, -35.8f, -80f, -80f)
                lineTo(0f, 176f)
                close()
            }
        }.build()
        return _UpRightFromSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UpRightFromSquare: ImageVector? = null
