package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationRipple16: ImageVector
    get() {
        if (_LocationRipple16 != null) {
            return _LocationRipple16!!
        }
        _LocationRipple16 = ImageVector.Builder(
            name = "LocationRipple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                curveToRelative(0f, 1.14f, 0.65f, 2.35f, 1.4f, 3.37f)
                arcTo(19.79f, 19.79f, 0f, false, false, 6.73f, 12f)
                curveToRelative(0.71f, 0.68f, 1.8f, 0.68f, 2.52f, 0f)
                curveToRelative(0.67f, -0.63f, 1.59f, -1.57f, 2.35f, -2.62f)
                curveTo(12.35f, 8.35f, 13f, 7.14f, 13f, 6f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
                moveToRelative(1.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(2.44f, 4.58f)
                lineToRelative(-0.7f, 0.82f)
                lineToRelative(0.48f, 0.16f)
                curveToRelative(0.46f, 0.17f, 0.8f, 0.35f, 1.02f, 0.54f)
                curveToRelative(0.22f, 0.19f, 0.26f, 0.32f, 0.26f, 0.4f)
                curveToRelative(0f, 0.08f, -0.04f, 0.21f, -0.26f, 0.4f)
                curveToRelative(-0.21f, 0.19f, -0.56f, 0.38f, -1.02f, 0.54f)
                curveToRelative(-0.93f, 0.34f, -2.24f, 0.56f, -3.72f, 0.56f)
                reflectiveCurveToRelative(-2.8f, -0.22f, -3.72f, -0.56f)
                curveToRelative(-0.46f, -0.16f, -0.8f, -0.35f, -1.02f, -0.54f)
                curveToRelative(-0.22f, -0.19f, -0.26f, -0.32f, -0.26f, -0.4f)
                curveToRelative(0f, -0.08f, 0.04f, -0.21f, 0.26f, -0.4f)
                curveToRelative(0.21f, -0.19f, 0.56f, -0.37f, 1.02f, -0.54f)
                lineToRelative(0.48f, -0.16f)
                lineToRelative(-0.7f, -0.82f)
                curveToRelative(-0.04f, 0f, -0.08f, 0.02f, -0.12f, 0.04f)
                curveToRelative(-0.53f, 0.19f, -1f, 0.43f, -1.33f, 0.72f)
                curveToRelative(-0.34f, 0.3f, -0.61f, 0.68f, -0.61f, 1.16f)
                curveToRelative(0f, 0.48f, 0.27f, 0.87f, 0.6f, 1.16f)
                curveToRelative(0.35f, 0.3f, 0.81f, 0.53f, 1.34f, 0.72f)
                curveTo(5f, 14.78f, 6.44f, 15f, 8f, 15f)
                curveToRelative(1.56f, 0f, 3f, -0.23f, 4.06f, -0.62f)
                curveToRelative(0.53f, -0.19f, 1f, -0.43f, 1.33f, -0.72f)
                curveToRelative(0.34f, -0.3f, 0.61f, -0.68f, 0.61f, -1.16f)
                curveToRelative(0f, -0.48f, -0.27f, -0.87f, -0.6f, -1.16f)
                arcToRelative(4.33f, 4.33f, 0f, false, false, -1.46f, -0.76f)
                close()
            }
        }.build()
        return _LocationRipple16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationRipple16: ImageVector? = null
