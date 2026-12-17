package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EyeLines20: ImageVector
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
                moveTo(10f, 6f)
                horizontalLineTo(3.92f)
                curveToRelative(0.27f, -0.34f, 0.57f, -0.68f, 0.92f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(4f)
                horizontalLineTo(6.18f)
                curveTo(7.21f, 3.4f, 8.47f, 3f, 10f, 3f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 6.08f, 3f)
                arcToRelative(9.73f, 9.73f, 0f, false, true, 1.56f, 2.96f)
                curveToRelative(0.06f, 0.2f, 0.11f, 0.4f, 0.11f, 0.54f)
                reflectiveCurveToRelative(-0.05f, 0.35f, -0.1f, 0.54f)
                arcTo(9.74f, 9.74f, 0f, false, true, 16.08f, 13f)
                arcTo(7.5f, 7.5f, 0f, false, true, 10f, 16f)
                curveToRelative(-1.53f, 0f, -2.8f, -0.4f, -3.82f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4.84f)
                arcToRelative(8.59f, 8.59f, 0f, false, true, -0.92f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-0.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                verticalLineTo(6f)
                close()
                moveTo(8.34f, 7f)
                horizontalLineToRelative(-5.1f)
                curveToRelative(-0.21f, 0.35f, -0.38f, 0.7f, -0.52f, 1f)
                horizontalLineTo(7.4f)
                curveToRelative(0.23f, -0.4f, 0.56f, -0.74f, 0.94f, -1f)
                close()
                moveToRelative(-1.3f, 2f)
                horizontalLineToRelative(-4.7f)
                curveToRelative(-0.05f, 0.18f, -0.09f, 0.37f, -0.09f, 0.5f)
                reflectiveCurveToRelative(0.04f, 0.32f, 0.1f, 0.5f)
                horizontalLineToRelative(4.7f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(0.36f, 2f)
                horizontalLineTo(2.72f)
                curveToRelative(0.14f, 0.3f, 0.3f, 0.65f, 0.52f, 1f)
                horizontalLineToRelative(5.1f)
                curveToRelative(-0.38f, -0.26f, -0.7f, -0.6f, -0.94f, -1f)
                close()
            }
        }.build()
        return _EyeLines20!!
    }

@Suppress("ObjectPropertyName")
private var _EyeLines20: ImageVector? = null
