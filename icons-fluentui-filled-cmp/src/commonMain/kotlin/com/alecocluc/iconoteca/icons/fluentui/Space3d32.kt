package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Space3d32: ImageVector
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
                verticalLineTo(21f)
                horizontalLineToRelative(-0.99f)
                lineToRelative(-4.39f, -5f)
                horizontalLineTo(27f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(3.38f)
                lineToRelative(-4.4f, 5f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                close()
                moveTo(21.48f, 23f)
                horizontalLineTo(29f)
                verticalLineToRelative(1.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-1.15f)
                lineToRelative(-0.4f, -1.3f)
                lineToRelative(-1.47f, -4.7f)
                close()
                moveToRelative(3.87f, -2f)
                horizontalLineToRelative(-4.5f)
                lineToRelative(-1.56f, -5f)
                horizontalLineToRelative(1.67f)
                lineToRelative(4.4f, 5f)
                close()
                moveToRelative(-12.11f, 0f)
                horizontalLineToRelative(5.52f)
                lineToRelative(-1.56f, -5f)
                horizontalLineToRelative(-2.4f)
                lineToRelative(-1.56f, 5f)
                close()
                moveToRelative(6.15f, 2f)
                horizontalLineTo(12.6f)
                lineToRelative(-1.87f, 6f)
                horizontalLineToRelative(10.52f)
                lineToRelative(-0.21f, -0.7f)
                lineToRelative(-1.66f, -5.3f)
                close()
                moveToRelative(-6.68f, -7f)
                lineToRelative(-1.57f, 5f)
                horizontalLineToRelative(-4.5f)
                lineToRelative(4.4f, -5f)
                horizontalLineToRelative(1.67f)
                close()
                moveTo(3f, 24.5f)
                verticalLineTo(23f)
                horizontalLineToRelative(7.52f)
                lineToRelative(-1.88f, 6f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                close()
            }
        }.build()
        return _Space3d32!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d32: ImageVector? = null
