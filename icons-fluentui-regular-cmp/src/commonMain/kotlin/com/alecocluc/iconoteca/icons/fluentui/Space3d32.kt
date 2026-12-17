package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Space3d32: ImageVector
    get() {
        if (_Space3d32 != null) {
            return _Space3d32!!
        }
        _Space3d32 = ImageVector.Builder(
            name = "Space3d32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveTo(7.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(22f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(5f, 19.85f)
                lineTo(7.5f, 17f)
                horizontalLineTo(5f)
                verticalLineToRelative(2.85f)
                close()
                moveTo(6.65f, 21f)
                horizontalLineToRelative(4.5f)
                lineToRelative(1.24f, -4f)
                horizontalLineToRelative(-2.23f)
                lineToRelative(-3.51f, 4f)
                close()
                moveTo(5f, 23f)
                verticalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(1.77f)
                lineToRelative(1.25f, -4f)
                horizontalLineTo(5f)
                close()
                moveToRelative(7.61f, 0f)
                lineToRelative(-1.25f, 4f)
                horizontalLineToRelative(9.28f)
                lineToRelative(-1.25f, -4f)
                horizontalLineTo(12.6f)
                close()
                moveToRelative(8.87f, 0f)
                lineToRelative(1.25f, 4f)
                horizontalLineToRelative(1.77f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(23f)
                horizontalLineToRelative(-5.52f)
                close()
                moveToRelative(3.87f, -2f)
                lineToRelative(-3.51f, -4f)
                horizontalLineTo(19.6f)
                lineToRelative(1.25f, 4f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(-6.59f, 0f)
                lineToRelative(-1.25f, -4f)
                horizontalLineTo(14.5f)
                lineToRelative(-1.25f, 4f)
                horizontalLineToRelative(5.52f)
                close()
                moveTo(27f, 19.85f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.5f)
                lineToRelative(2.5f, 2.85f)
                close()
            }
        }.build()
        return _Space3d32!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d32: ImageVector? = null
