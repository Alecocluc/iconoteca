package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Stream48: ImageVector
    get() {
        if (_Stream48 != null) {
            return _Stream48!!
        }
        _Stream48 = ImageVector.Builder(
            name = "Stream48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30.25f, 6.5f)
                curveToRelative(-7.04f, 0f, -12.75f, 5.7f, -12.75f, 12.75f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 4f, -3.25f, 7.25f, -7.25f, 7.25f)
                horizontalLineToRelative(-5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 15f, 20.25f)
                verticalLineToRelative(-1f)
                curveTo(15f, 10.83f, 21.83f, 4f, 30.25f, 4f)
                horizontalLineToRelative(4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveToRelative(2f, 8f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, -6.75f, 6.75f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 7.32f, -5.93f, 13.25f, -13.25f, 13.25f)
                horizontalLineToRelative(-7f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(7f)
                curveTo(18.19f, 33f, 23f, 28.19f, 23f, 22.25f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -5.1f, 4.14f, -9.25f, 9.25f, -9.25f)
                horizontalLineToRelative(10.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-10.5f)
                close()
                moveToRelative(1.25f, 9.61f)
                curveToRelative(0f, -0.89f, 0.72f, -1.61f, 1.61f, -1.61f)
                horizontalLineToRelative(7.64f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.64f)
                arcTo(4.11f, 4.11f, 0f, false, false, 31f, 24.11f)
                curveTo(31f, 33.44f, 23.44f, 41f, 14.11f, 41f)
                horizontalLineToRelative(-0.86f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(0.86f)
                curveToRelative(10.71f, 0f, 19.39f, -8.68f, 19.39f, -19.39f)
                close()
            }
        }.build()
        return _Stream48!!
    }

@Suppress("ObjectPropertyName")
private var _Stream48: ImageVector? = null
