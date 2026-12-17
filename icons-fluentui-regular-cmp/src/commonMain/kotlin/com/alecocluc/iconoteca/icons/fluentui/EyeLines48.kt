package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeLines48: ImageVector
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
                moveTo(4.98f, 20.5f)
                horizontalLineToRelative(13.54f)
                curveToRelative(-0.47f, 0.74f, -0.8f, 1.6f, -0.94f, 2.5f)
                horizontalLineTo(4.15f)
                lineToRelative(0.1f, -0.42f)
                curveToRelative(0.17f, -0.57f, 0.4f, -1.28f, 0.73f, -2.08f)
                close()
                moveTo(4.15f, 25f)
                horizontalLineToRelative(13.43f)
                curveToRelative(0.14f, 0.9f, 0.47f, 1.76f, 0.94f, 2.5f)
                horizontalLineTo(4.98f)
                arcToRelative(19.31f, 19.31f, 0f, false, true, -0.83f, -2.5f)
                close()
                moveTo(24f, 7f)
                curveToRelative(-3.92f, 0f, -7.14f, 1f, -9.77f, 2.5f)
                horizontalLineTo(24f)
                curveToRelative(6.73f, 0f, 11.08f, 3.32f, 13.8f, 6.85f)
                arcToRelative(22.26f, 22.26f, 0f, false, true, 3.53f, 6.9f)
                arcToRelative(5.68f, 5.68f, 0f, false, true, 0.17f, 0.75f)
                arcToRelative(16.89f, 16.89f, 0f, false, true, -0.8f, 2.59f)
                arcToRelative(22.26f, 22.26f, 0f, false, true, -2.9f, 5.06f)
                arcTo(16.75f, 16.75f, 0f, false, true, 24f, 38.5f)
                horizontalLineToRelative(-9.77f)
                arcTo(19.16f, 19.16f, 0f, false, false, 24f, 41f)
                curveToRelative(7.7f, 0f, 12.72f, -3.84f, 15.77f, -7.83f)
                arcToRelative(24.76f, 24.76f, 0f, false, false, 3.97f, -7.75f)
                curveToRelative(0.15f, -0.53f, 0.26f, -1.06f, 0.26f, -1.42f)
                curveToRelative(0f, -0.36f, -0.11f, -0.89f, -0.26f, -1.42f)
                arcToRelative(24.76f, 24.76f, 0f, false, false, -3.97f, -7.75f)
                arcTo(19.25f, 19.25f, 0f, false, false, 24f, 7f)
                close()
                moveToRelative(-12.62f, 4.5f)
                horizontalLineTo(24f)
                verticalLineTo(14f)
                horizontalLineTo(8.89f)
                arcToRelative(21.1f, 21.1f, 0f, false, true, 2.49f, -2.5f)
                close()
                moveToRelative(-4f, 4.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(-1f)
                arcToRelative(9f, 9f, 0f, true, true, 0f, 18f)
                verticalLineToRelative(-1f)
                horizontalLineTo(7.38f)
                curveToRelative(-0.58f, -0.85f, -1.07f, -1.7f, -1.48f, -2.5f)
                horizontalLineToRelative(14.63f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 3.47f, -12f)
                curveToRelative(-1.28f, 0f, -2.46f, 0.37f, -3.47f, 1f)
                horizontalLineTo(5.9f)
                curveToRelative(0.41f, -0.8f, 0.9f, -1.65f, 1.48f, -2.5f)
                close()
                moveToRelative(1.5f, 18f)
                horizontalLineTo(24f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(11.38f)
                arcToRelative(21.1f, 21.1f, 0f, false, true, -2.5f, -2.5f)
                close()
                moveTo(24f, 34f)
                verticalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _EyeLines48!!
    }

@Suppress("ObjectPropertyName")
private var _EyeLines48: ImageVector? = null
