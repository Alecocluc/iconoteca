package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCopy20: ImageVector
    get() {
        if (_TableCopy20 != null) {
            return _TableCopy20!!
        }
        _TableCopy20 = ImageVector.Builder(
            name = "TableCopy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                verticalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(6.24f)
                arcTo(3f, 3f, 0f, false, true, 12f, 17f)
                horizontalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, -2.24f)
                verticalLineTo(6f)
                close()
                moveToRelative(4f, 6f)
                verticalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(5f, 0f)
                verticalLineToRelative(3f)
                horizontalLineTo(9f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                close()
                moveTo(8f, 7f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(5f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                close()
                moveTo(8f, 6f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5f, -3f)
                verticalLineToRelative(3f)
                horizontalLineTo(9f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _TableCopy20!!
    }

@Suppress("ObjectPropertyName")
private var _TableCopy20: ImageVector? = null
