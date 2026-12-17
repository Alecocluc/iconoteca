package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationRipple20: ImageVector
    get() {
        if (_LocationRipple20 != null) {
            return _LocationRipple20!!
        }
        _LocationRipple20 = ImageVector.Builder(
            name = "LocationRipple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                curveToRelative(0f, 1.13f, 0.67f, 2.44f, 1.61f, 3.71f)
                arcToRelative(22.92f, 22.92f, 0f, false, false, 2.82f, 3.07f)
                curveToRelative(0.33f, 0.3f, 0.81f, 0.3f, 1.14f, 0f)
                curveToRelative(0.77f, -0.71f, 1.9f, -1.82f, 2.82f, -3.07f)
                curveTo(14.33f, 10.44f, 15f, 9.13f, 15f, 8f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
                moveTo(4f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                curveToRelative(0f, 1.47f, -0.84f, 3f, -1.8f, 4.3f)
                arcToRelative(23.92f, 23.92f, 0f, false, true, -2.95f, 3.21f)
                curveToRelative(-0.71f, 0.66f, -1.79f, 0.66f, -2.5f, 0f)
                arcToRelative(23.9f, 23.9f, 0f, false, true, -2.94f, -3.2f)
                curveTo(4.84f, 11f, 4f, 9.47f, 4f, 8f)
                close()
                moveToRelative(6f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(7.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(6.92f, 5.64f)
                curveToRelative(-0.24f, 0.29f, -0.48f, 0.56f, -0.72f, 0.82f)
                curveToRelative(0.26f, 0.08f, 0.5f, 0.15f, 0.72f, 0.24f)
                curveToRelative(0.55f, 0.21f, 0.97f, 0.45f, 1.23f, 0.7f)
                curveToRelative(0.27f, 0.24f, 0.35f, 0.44f, 0.35f, 0.6f)
                curveToRelative(0f, 0.16f, -0.08f, 0.36f, -0.35f, 0.6f)
                curveToRelative(-0.26f, 0.25f, -0.68f, 0.49f, -1.23f, 0.7f)
                curveToRelative(-1.1f, 0.43f, -2.67f, 0.7f, -4.42f, 0.7f)
                reflectiveCurveToRelative(-3.31f, -0.27f, -4.42f, -0.7f)
                arcToRelative(3.99f, 3.99f, 0f, false, true, -1.23f, -0.7f)
                curveToRelative(-0.27f, -0.24f, -0.35f, -0.44f, -0.35f, -0.6f)
                curveToRelative(0f, -0.16f, 0.08f, -0.36f, 0.35f, -0.6f)
                curveToRelative(0.26f, -0.25f, 0.68f, -0.49f, 1.23f, -0.7f)
                curveToRelative(0.22f, -0.09f, 0.46f, -0.16f, 0.72f, -0.24f)
                curveToRelative(-0.24f, -0.26f, -0.48f, -0.53f, -0.72f, -0.82f)
                lineToRelative(-0.36f, 0.13f)
                curveToRelative(-0.62f, 0.23f, -1.15f, 0.53f, -1.55f, 0.89f)
                curveTo(3.28f, 15f, 3f, 15.46f, 3f, 16f)
                curveToRelative(0f, 0.53f, 0.28f, 0.99f, 0.67f, 1.34f)
                curveToRelative(0.4f, 0.36f, 0.93f, 0.66f, 1.55f, 0.9f)
                curveToRelative(1.25f, 0.47f, 2.94f, 0.76f, 4.78f, 0.76f)
                curveToRelative(1.84f, 0f, 3.53f, -0.29f, 4.78f, -0.77f)
                arcToRelative(4.96f, 4.96f, 0f, false, false, 1.55f, -0.89f)
                curveToRelative(0.39f, -0.35f, 0.67f, -0.8f, 0.67f, -1.34f)
                curveToRelative(0f, -0.53f, -0.28f, -0.99f, -0.67f, -1.34f)
                arcToRelative(4.96f, 4.96f, 0f, false, false, -1.91f, -1.02f)
                close()
            }
        }.build()
        return _LocationRipple20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationRipple20: ImageVector? = null
