package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellsSplit20: ImageVector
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
                moveTo(10f, 8f)
                verticalLineToRelative(4f)
                horizontalLineTo(9f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(7f, -2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(-13f, 9f)
                verticalLineTo(14f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                close()
                moveTo(9f, 4f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.64f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.5f, 4f)
                horizontalLineTo(9f)
                close()
                moveToRelative(1f, 2f)
                verticalLineTo(4f)
                horizontalLineToRelative(4.64f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(6f, 7f)
                horizontalLineTo(4f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineToRelative(0.14f)
                arcTo(1.5f, 1.5f, 0f, false, true, 14.5f, 16f)
                horizontalLineTo(10f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _TableCellsSplit20!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsSplit20: ImageVector? = null
