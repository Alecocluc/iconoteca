package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CompassTrueNorth20: ImageVector
    get() {
        if (_CompassTrueNorth20 != null) {
            return _CompassTrueNorth20!!
        }
        _CompassTrueNorth20 = ImageVector.Builder(
            name = "CompassTrueNorth20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(0f, 1.5f)
                curveToRelative(0.39f, 0f, 0.78f, 0.22f, 0.94f, 0.65f)
                lineToRelative(0.9f, 2.44f)
                lineToRelative(0.05f, 0.13f)
                curveToRelative(0.14f, 0.34f, 0.27f, 0.7f, 0.38f, 1.04f)
                verticalLineToRelative(0.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 2.42f)
                verticalLineToRelative(0.04f)
                curveToRelative(-0.11f, 0.35f, -0.24f, 0.7f, -0.38f, 1.03f)
                lineToRelative(-0.04f, 0.1f)
                lineToRelative(-0.91f, 2.47f)
                arcToRelative(1f, 1f, 0f, false, true, -1.88f, 0f)
                lineToRelative(-0.93f, -2.53f)
                lineToRelative(-0.02f, -0.04f)
                arcToRelative(12.7f, 12.7f, 0f, false, true, -0.36f, -0.97f)
                lineToRelative(-0.03f, -0.1f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -2.42f)
                lineToRelative(0.03f, -0.09f)
                curveToRelative(0.1f, -0.3f, 0.2f, -0.6f, 0.32f, -0.9f)
                lineToRelative(0.99f, -2.65f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, 0.93f, -0.65f)
                close()
                moveToRelative(1.4f, 6.14f)
                curveToRelative(-0.16f, 0.1f, -0.34f, 0.19f, -0.54f, 0.24f)
                curveToRelative(-0.56f, 0.16f, -1.16f, 0.16f, -1.72f, 0f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -0.54f, -0.24f)
                lineToRelative(0.1f, 0.34f)
                lineToRelative(0.36f, 0.99f)
                arcToRelative(26f, 26f, 0f, false, false, 0.94f, 1.98f)
                curveToRelative(0.27f, -0.52f, 0.62f, -1.22f, 0.91f, -1.93f)
                lineToRelative(0.4f, -1.09f)
                lineToRelative(0.09f, -0.29f)
                close()
                moveTo(10f, 6.04f)
                curveToRelative(-0.28f, 0.54f, -0.63f, 1.26f, -0.93f, 1.97f)
                lineToRelative(-0.3f, 0.8f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.63f, 1.1f)
                curveToRelative(0.4f, 0.12f, 0.8f, 0.11f, 1.2f, 0f)
                curveToRelative(0.5f, -0.13f, 0.78f, -0.67f, 0.6f, -1.16f)
                lineToRelative(-0.32f, -0.86f)
                curveToRelative(-0.29f, -0.67f, -0.62f, -1.34f, -0.88f, -1.84f)
                close()
            }
        }.build()
        return _CompassTrueNorth20!!
    }

@Suppress("ObjectPropertyName")
private var _CompassTrueNorth20: ImageVector? = null
