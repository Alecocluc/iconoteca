package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellsSplit16: ImageVector
    get() {
        if (_TableCellsSplit16 != null) {
            return _TableCellsSplit16!!
        }
        _TableCellsSplit16 = ImageVector.Builder(
            name = "TableCellsSplit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4f)
                horizontalLineToRelative(5.95f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, -2f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                close()
                moveTo(7f, 2f)
                horizontalLineTo(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 2f)
                horizontalLineTo(7f)
                verticalLineTo(2f)
                close()
                moveToRelative(1f, 12f)
                horizontalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.45f, -2f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-1f, -2f)
                horizontalLineTo(2.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.45f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-5f, -1f)
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(6f)
                horizontalLineTo(2f)
                close()
                moveToRelative(5f, -5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1f)
                verticalLineTo(6f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _TableCellsSplit16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsSplit16: ImageVector? = null
