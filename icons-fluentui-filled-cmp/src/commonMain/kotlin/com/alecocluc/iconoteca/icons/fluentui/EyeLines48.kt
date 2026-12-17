package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EyeLines48: ImageVector
    get() {
        if (_EyeLines48 != null) {
            return _EyeLines48!!
        }
        _EyeLines48 = ImageVector.Builder(
            name = "EyeLines48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.23f, 9.5f)
                curveTo(16.86f, 8f, 20.08f, 7f, 24f, 7f)
                curveToRelative(7.7f, 0f, 12.72f, 3.84f, 15.78f, 7.83f)
                arcToRelative(24.76f, 24.76f, 0f, false, true, 3.96f, 7.75f)
                curveToRelative(0.15f, 0.53f, 0.26f, 1.06f, 0.26f, 1.42f)
                curveToRelative(0f, 0.36f, -0.11f, 0.89f, -0.26f, 1.42f)
                curveToRelative(-0.16f, 0.58f, -0.4f, 1.3f, -0.73f, 2.12f)
                arcToRelative(24.76f, 24.76f, 0f, false, true, -3.23f, 5.63f)
                arcTo(19.25f, 19.25f, 0f, false, true, 24f, 41f)
                curveToRelative(-3.92f, 0f, -7.14f, -1f, -9.77f, -2.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(-2f)
                horizontalLineTo(11.38f)
                arcTo(21.1f, 21.1f, 0f, false, true, 8.9f, 34f)
                horizontalLineTo(24f)
                verticalLineToRelative(-2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8.9f)
                arcToRelative(21.1f, 21.1f, 0f, false, true, 2.48f, -2.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-9.77f)
                close()
                moveToRelative(3.96f, 9f)
                horizontalLineTo(5.9f)
                curveToRelative(0.41f, -0.8f, 0.9f, -1.65f, 1.48f, -2.5f)
                horizontalLineTo(24f)
                curveToRelative(-2.29f, 0f, -4.35f, 0.96f, -5.81f, 2.5f)
                close()
                moveToRelative(-1.39f, 2f)
                horizontalLineTo(4.98f)
                arcToRelative(19.31f, 19.31f, 0f, false, false, -0.83f, 2.5f)
                horizontalLineToRelative(11.91f)
                curveToRelative(0.11f, -0.89f, 0.37f, -1.73f, 0.74f, -2.5f)
                close()
                moveToRelative(-0.74f, 4.5f)
                horizontalLineTo(4.15f)
                lineToRelative(0.1f, 0.42f)
                curveToRelative(0.17f, 0.57f, 0.4f, 1.28f, 0.73f, 2.08f)
                horizontalLineTo(16.8f)
                arcToRelative(7.95f, 7.95f, 0f, false, true, -0.74f, -2.5f)
                close()
                moveToRelative(2.13f, 4.5f)
                arcToRelative(7.98f, 7.98f, 0f, false, false, 5.8f, 2.5f)
                horizontalLineTo(7.4f)
                curveToRelative(-0.59f, -0.85f, -1.08f, -1.7f, -1.49f, -2.5f)
                horizontalLineTo(18.2f)
                close()
            }
        }.build()
        return _EyeLines48!!
    }

@Suppress("ObjectPropertyName")
private var _EyeLines48: ImageVector? = null
