package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCursor16: ImageVector
    get() {
        if (_TableCursor16 != null) {
            return _TableCursor16!!
        }
        _TableCursor16 = ImageVector.Builder(
            name = "TableCursor16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(6f, 5f)
                verticalLineTo(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                horizontalLineTo(6f)
                close()
                moveTo(2f, 6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                verticalLineTo(6f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(7.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9.5f, 6f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8f, 3.84f)
                lineToRelative(-3f, -2.97f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3.84f)
                close()
                moveTo(8f, 11f)
                verticalLineToRelative(3f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-6f, 0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(12f, -6.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(2f)
                horizontalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                close()
                moveTo(9.86f, 7.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 7.5f)
                verticalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.3f)
                lineToRelative(2f, -2.65f)
                lineToRelative(3.5f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.84f)
                lineToRelative(-6f, -5.94f)
                close()
            }
        }.build()
        return _TableCursor16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCursor16: ImageVector? = null
