package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeLines20: ImageVector
    get() {
        if (_EyeLines20 != null) {
            return _EyeLines20!!
        }
        _EyeLines20 = ImageVector.Builder(
            name = "EyeLines20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                curveToRelative(-1.53f, 0f, -2.8f, 0.4f, -3.82f, 1f)
                horizontalLineTo(10f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 5.3f, 2.62f)
                arcToRelative(8.73f, 8.73f, 0f, false, true, 1.38f, 2.62f)
                curveToRelative(0.05f, 0.14f, 0.06f, 0.22f, 0.07f, 0.25f)
                verticalLineToRelative(0.01f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -0.32f, 0.94f)
                curveToRelative(-0.24f, 0.57f, -0.6f, 1.26f, -1.14f, 1.94f)
                arcTo(6.5f, 6.5f, 0f, false, true, 10f, 15f)
                horizontalLineTo(6.18f)
                curveToRelative(1.03f, 0.6f, 2.29f, 1f, 3.82f, 1f)
                arcToRelative(7.44f, 7.44f, 0f, false, false, 6.08f, -3f)
                arcToRelative(9.74f, 9.74f, 0f, false, false, 1.56f, -2.96f)
                curveToRelative(0.06f, -0.2f, 0.11f, -0.4f, 0.11f, -0.54f)
                reflectiveCurveToRelative(-0.05f, -0.35f, -0.1f, -0.54f)
                arcTo(9.73f, 9.73f, 0f, false, false, 16.08f, 6f)
                arcTo(7.44f, 7.44f, 0f, false, false, 10f, 3f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineTo(3.92f)
                curveToRelative(0.27f, -0.34f, 0.57f, -0.68f, 0.92f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                verticalLineToRelative(1f)
                horizontalLineTo(3.24f)
                curveToRelative(-0.21f, 0.35f, -0.38f, 0.7f, -0.52f, 1f)
                horizontalLineTo(8f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 3f)
                horizontalLineTo(2.72f)
                curveToRelative(0.14f, 0.3f, 0.3f, 0.65f, 0.52f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, 0f)
                horizontalLineTo(3.92f)
                curveToRelative(0.27f, 0.34f, 0.57f, 0.68f, 0.92f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                close()
                moveTo(7.55f, 9f)
                horizontalLineToRelative(-5.2f)
                curveToRelative(-0.06f, 0.18f, -0.1f, 0.37f, -0.1f, 0.5f)
                reflectiveCurveToRelative(0.04f, 0.32f, 0.1f, 0.5f)
                horizontalLineToRelative(5.2f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _EyeLines20!!
    }

@Suppress("ObjectPropertyName")
private var _EyeLines20: ImageVector? = null
