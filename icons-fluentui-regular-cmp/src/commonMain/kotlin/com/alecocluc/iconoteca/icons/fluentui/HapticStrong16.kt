package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HapticStrong16: ImageVector
    get() {
        if (_HapticStrong16 != null) {
            return _HapticStrong16!!
        }
        _HapticStrong16 = ImageVector.Builder(
            name = "HapticStrong16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 14f)
                lineTo(6.4f, 14f)
                curveToRelative(-0.35f, -0.07f, -3.4f, -0.77f, -3.4f, -2.74f)
                curveToRelative(0f, -1.11f, 0.98f, -1.64f, 1.76f, -2.07f)
                curveTo(5.53f, 8.76f, 6f, 8.48f, 6f, 8f)
                curveToRelative(0f, -0.48f, -0.47f, -0.76f, -1.24f, -1.18f)
                curveTo(3.98f, 6.4f, 3f, 5.86f, 3f, 4.75f)
                curveTo(3f, 2.77f, 6.05f, 2.08f, 6.4f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.2f, 0.98f)
                curveToRelative(-0.67f, 0.14f, -2.6f, 0.77f, -2.6f, 1.76f)
                curveToRelative(0f, 0.48f, 0.47f, 0.76f, 1.24f, 1.18f)
                curveTo(6.02f, 6.36f, 7f, 6.88f, 7f, 8f)
                reflectiveCurveToRelative(-0.98f, 1.65f, -1.76f, 2.07f)
                curveToRelative(-0.77f, 0.42f, -1.24f, 0.7f, -1.24f, 1.19f)
                curveToRelative(0f, 0.99f, 1.93f, 1.62f, 2.6f, 1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, 0.99f)
                close()
                moveToRelative(5.49f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.39f, -0.59f)
                curveToRelative(-0.67f, -0.14f, -2.6f, -0.77f, -2.6f, -1.76f)
                curveToRelative(0f, -0.48f, 0.47f, -0.77f, 1.24f, -1.19f)
                curveTo(11.02f, 9.64f, 12f, 9.11f, 12f, 8f)
                curveToRelative(0f, -1.1f, -0.98f, -1.63f, -1.76f, -2.06f)
                curveTo(9.47f, 5.51f, 9f, 5.23f, 9f, 4.75f)
                curveToRelative(0f, -1f, 1.93f, -1.62f, 2.6f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.2f, -0.98f)
                curveToRelative(-0.35f, 0.07f, -3.4f, 0.76f, -3.4f, 2.74f)
                curveToRelative(0f, 1.1f, 0.98f, 1.64f, 1.76f, 2.06f)
                curveToRelative(0.77f, 0.42f, 1.24f, 0.7f, 1.24f, 1.18f)
                reflectiveCurveToRelative(-0.47f, 0.77f, -1.24f, 1.2f)
                curveTo(8.98f, 9.6f, 8f, 10.13f, 8f, 11.24f)
                curveToRelative(0f, 1.97f, 3.05f, 2.67f, 3.4f, 2.74f)
                lineToRelative(0.1f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.49f, -0.4f)
                close()
            }
        }.build()
        return _HapticStrong16!!
    }

@Suppress("ObjectPropertyName")
private var _HapticStrong16: ImageVector? = null
