package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AirplaneTakeOff16: ImageVector
    get() {
        if (_AirplaneTakeOff16 != null) {
            return _AirplaneTakeOff16!!
        }
        _AirplaneTakeOff16 = ImageVector.Builder(
            name = "AirplaneTakeOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.6f, 3.74f)
                curveToRelative(-0.12f, 0.14f, -0.21f, 0.28f, -0.3f, 0.41f)
                curveToRelative(-0.28f, 0.43f, -0.66f, 0.74f, -1.1f, 0.86f)
                lineToRelative(-3.43f, 0.9f)
                lineToRelative(-0.6f, -1.25f)
                curveTo(2.64f, 3.57f, 1f, 3.95f, 1f, 5.16f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.16f, 1.1f, 2f, 2.22f, 1.68f)
                lineToRelative(3.11f, -0.87f)
                lineToRelative(-0.31f, 1.4f)
                curveToRelative(-0.36f, 1.61f, 1.76f, 2.54f, 2.7f, 1.19f)
                lineToRelative(3.1f, -4.48f)
                lineToRelative(2.23f, -0.82f)
                lineToRelative(0.15f, -0.07f)
                curveToRelative(0.62f, -0.3f, 0.98f, -1.03f, 0.71f, -1.7f)
                verticalLineTo(4.3f)
                curveToRelative(-0.04f, -0.1f, -0.1f, -0.2f, -0.16f, -0.29f)
                lineTo(14.72f, 4f)
                arcToRelative(7.22f, 7.22f, 0f, false, false, -0.22f, -0.29f)
                curveToRelative(-0.63f, -0.77f, -1.65f, -1.7f, -3f, -1.7f)
                curveToRelative(-0.2f, 0f, -0.38f, 0.02f, -0.57f, 0.06f)
                curveToRelative(-0.54f, 0.11f, -1.02f, 0.39f, -1.41f, 0.7f)
                curveToRelative(-0.36f, 0.3f, -0.66f, 0.64f, -0.91f, 0.96f)
                lineToRelative(-0.02f, 0.02f)
                close()
                moveToRelative(-4.16f, 0.96f)
                lineToRelative(-0.1f, -0.13f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 2.17f, -2.29f)
                lineToRelative(1.27f, 0.87f)
                lineToRelative(-0.31f, 0.45f)
                curveToRelative(-0.19f, 0.28f, -0.39f, 0.4f, -0.52f, 0.44f)
                lineToRelative(-2.5f, 0.66f)
                close()
                moveTo(1.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
            }
        }.build()
        return _AirplaneTakeOff16!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTakeOff16: ImageVector? = null
