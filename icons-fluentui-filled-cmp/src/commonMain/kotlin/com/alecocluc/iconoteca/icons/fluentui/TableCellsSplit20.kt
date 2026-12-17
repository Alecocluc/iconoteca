package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellsSplit20: ImageVector
    get() {
        if (_TableCellsSplit20 != null) {
            return _TableCellsSplit20!!
        }
        _TableCellsSplit20 = ImageVector.Builder(
            name = "TableCellsSplit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineTo(10f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(7f, 7f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(-7f, -5f)
                verticalLineToRelative(4f)
                horizontalLineTo(9f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(0f, 9f)
                horizontalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-1f, -3f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineTo(9f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(0f, -8f)
                verticalLineTo(3f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _TableCellsSplit20!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsSplit20: ImageVector? = null
