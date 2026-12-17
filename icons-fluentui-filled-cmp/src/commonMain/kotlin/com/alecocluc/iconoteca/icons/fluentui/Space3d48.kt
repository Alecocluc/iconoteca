package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Space3d48: ImageVector
    get() {
        if (_Space3d48 != null) {
            return _Space3d48!!
        }
        _Space3d48 = ImageVector.Builder(
            name = "Space3d48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineTo(31f)
                horizontalLineToRelative(-1.77f)
                lineToRelative(-4.88f, -7f)
                horizontalLineToRelative(4.15f)
                verticalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(24f)
                horizontalLineToRelative(4.15f)
                lineToRelative(-4.88f, 7f)
                horizontalLineTo(6f)
                verticalLineTo(12.25f)
                close()
                moveTo(37.19f, 31f)
                horizontalLineToRelative(-6.5f)
                lineToRelative(-2.2f, -7f)
                horizontalLineToRelative(3.82f)
                lineToRelative(4.88f, 7f)
                close()
                moveToRelative(-9.13f, 0f)
                horizontalLineToRelative(-8.12f)
                lineToRelative(2.19f, -7f)
                horizontalLineToRelative(3.74f)
                lineToRelative(2.2f, 7f)
                close()
                moveToRelative(0.78f, 2.5f)
                horizontalLineToRelative(-9.68f)
                lineToRelative(-2.47f, 7.87f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.2f, 0.62f)
                horizontalLineToRelative(15f)
                lineToRelative(-0.18f, -0.63f)
                lineToRelative(-2.47f, -7.87f)
                close()
                moveTo(19.51f, 24f)
                lineToRelative(-2.2f, 7f)
                horizontalLineToRelative(-6.5f)
                lineToRelative(4.88f, -7f)
                horizontalLineToRelative(3.82f)
                close()
                moveToRelative(-2.97f, 9.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.25f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(1.62f)
                lineToRelative(0.44f, -1.37f)
                verticalLineToRelative(-0.01f)
                lineToRelative(2.23f, -7.12f)
                close()
                moveToRelative(25.46f, 0f)
                horizontalLineTo(31.46f)
                lineToRelative(2.23f, 7.13f)
                lineToRelative(0.42f, 1.37f)
                horizontalLineToRelative(1.64f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineTo(33.5f)
                close()
            }
        }.build()
        return _Space3d48!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d48: ImageVector? = null
