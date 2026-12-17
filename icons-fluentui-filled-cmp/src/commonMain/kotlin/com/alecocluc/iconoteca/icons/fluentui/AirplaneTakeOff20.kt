package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AirplaneTakeOff20: ImageVector
    get() {
        if (_AirplaneTakeOff20 != null) {
            return _AirplaneTakeOff20!!
        }
        _AirplaneTakeOff20 = ImageVector.Builder(
            name = "AirplaneTakeOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.68f, 5.16f)
                lineToRelative(-0.38f, 0.33f)
                curveToRelative(-0.23f, 0.21f, -0.48f, 0.38f, -0.74f, 0.46f)
                lineTo(4.76f, 7.9f)
                lineToRelative(-0.6f, -1.23f)
                arcToRelative(1.19f, 1.19f, 0f, false, false, -0.24f, -0.34f)
                curveToRelative(-0.62f, -0.6f, -1.74f, -0.27f, -1.9f, 0.62f)
                lineTo(2f, 7.16f)
                verticalLineToRelative(2.99f)
                curveToRelative(0f, 1.2f, 1.18f, 2.04f, 2.32f, 1.65f)
                lineToRelative(3.02f, -1.04f)
                lineToRelative(-0.3f, 1.46f)
                curveToRelative(-0.3f, 1.56f, 1.7f, 2.47f, 2.66f, 1.21f)
                lineToRelative(3.1f, -4f)
                lineToRelative(4.18f, -1.35f)
                curveToRelative(0.84f, -0.27f, 1.33f, -1.28f, 0.74f, -2.1f)
                curveToRelative(-0.52f, -0.7f, -1.43f, -1.68f, -2.67f, -1.92f)
                arcToRelative(2.98f, 2.98f, 0f, false, false, -0.88f, -0.04f)
                arcToRelative(4.9f, 4.9f, 0f, false, false, -2.5f, 1.14f)
                close()
                moveToRelative(-2.57f, 0.22f)
                lineTo(5.38f, 6.62f)
                lineToRelative(-0.04f, -0.05f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 2.17f, -2.29f)
                lineToRelative(1.6f, 1.1f)
                close()
                moveTo(2.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
            }
        }.build()
        return _AirplaneTakeOff20!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTakeOff20: ImageVector? = null
