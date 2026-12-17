package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ShieldError32: ImageVector
    get() {
        if (_ShieldError32 != null) {
            return _ShieldError32!!
        }
        _ShieldError32 = ImageVector.Builder(
            name = "ShieldError32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-10f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(1f, 15f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-0.67f, -20.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                curveToRelative(-2.17f, 1.92f, -5.21f, 3.15f, -7.75f, 3.89f)
                arcTo(30.5f, 30.5f, 0f, false, true, 3.44f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, 0.5f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.94f, 2.1f, 7.19f, 4.73f, 9.56f)
                arcToRelative(19.44f, 19.44f, 0f, false, false, 8.16f, 4.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.22f, 0f)
                arcToRelative(19.44f, 19.44f, 0f, false, false, 8.16f, -4.43f)
                curveTo(26.9f, 23.19f, 29f, 19.94f, 29f, 16f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, -0.5f)
                curveToRelative(-1.52f, -0.2f, -3.02f, -0.55f, -4.48f, -0.98f)
                curveToRelative(-2.54f, -0.74f, -5.58f, -1.97f, -7.75f, -3.9f)
                close()
                moveTo(28f, 16f)
                curveToRelative(0f, 3.56f, -1.9f, 6.56f, -4.4f, 8.82f)
                arcToRelative(18.56f, 18.56f, 0f, false, true, -7.6f, 4.17f)
                arcToRelative(18.56f, 18.56f, 0f, false, true, -7.6f, -4.17f)
                curveTo(5.9f, 22.56f, 4f, 19.56f, 4f, 16f)
                verticalLineTo(7.93f)
                curveToRelative(0.73f, -0.11f, 2.32f, -0.4f, 4.2f, -0.95f)
                curveToRelative(2.47f, -0.72f, 5.5f, -1.91f, 7.8f, -3.82f)
                curveToRelative(2.3f, 1.9f, 5.33f, 3.1f, 7.8f, 3.82f)
                curveToRelative(1.88f, 0.55f, 3.47f, 0.84f, 4.2f, 0.95f)
                verticalLineTo(16f)
                close()
            }
        }.build()
        return _ShieldError32!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldError32: ImageVector? = null
