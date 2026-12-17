package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMultiple20: ImageVector
    get() {
        if (_TableMultiple20 != null) {
            return _TableMultiple20!!
        }
        _TableMultiple20 = ImageVector.Builder(
            name = "TableMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5.76f)
                arcTo(3f, 3f, 0f, false, true, 17f, 8f)
                verticalLineToRelative(4f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, -2.24f, -1f)
                horizontalLineTo(12f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(5.76f)
                close()
                moveTo(6f, 15f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-9f, -1f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                close()
                moveTo(6f, 6f)
                horizontalLineTo(3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(1f, -3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _TableMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _TableMultiple20: ImageVector? = null
