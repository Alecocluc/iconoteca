package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SignalWifi4BarLock: ImageVector
    get() {
        if (_SignalWifi4BarLock != null) {
            return _SignalWifi4BarLock!!
        }
        _SignalWifi4BarLock = ImageVector.Builder(
            name = "SignalWifi4BarLock",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.98f, 11f)
                lineTo(24f, 8.98f)
                arcTo(16.88f, 16.88f, 0f, false, false, 12f, 4f)
                curveTo(7.31f, 4f, 3.07f, 5.9f, 0f, 8.98f)
                lineToRelative(6.35f, 6.36f)
                lineTo(12f, 21f)
                lineToRelative(3.05f, -3.05f)
                verticalLineTo(15f)
                curveToRelative(0f, -0.45f, 0.09f, -0.88f, 0.23f, -1.29f)
                curveToRelative(0.54f, -1.57f, 2.01f, -2.71f, 3.77f, -2.71f)
                horizontalLineToRelative(2.93f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 15.11f)
                curveToRelative(0f, -1f, -0.68f, -1.92f, -1.66f, -2.08f)
                curveToRelative(-0.12f, -0.02f, -0.24f, -0.02f, -0.36f, -0.02f)
                horizontalLineToRelative(-0.01f)
                curveToRelative(-1.09f, 0.02f, -1.97f, 0.9f, -1.97f, 1.99f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.89f)
                close()
                moveTo(21f, 16f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _SignalWifi4BarLock!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifi4BarLock: ImageVector? = null
