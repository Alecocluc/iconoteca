package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellsSplit16: ImageVector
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
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(3.09f, 4f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                horizontalLineTo(4.5f)
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.41f, 1f)
                close()
                moveTo(8f, 3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4.91f)
                curveToRelative(-0.2f, -0.58f, -0.76f, -1f, -1.41f, -1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(5f, 2f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(10f)
                verticalLineTo(5f)
                close()
                moveToRelative(-0.09f, 7f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.65f, 0f, 1.2f, -0.42f, 1.41f, -1f)
                close()
                moveTo(7f, 13f)
                verticalLineToRelative(-1f)
                horizontalLineTo(3.09f)
                curveToRelative(0.2f, 0.58f, 0.76f, 1f, 1.41f, 1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, -3f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _TableCellsSplit16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsSplit16: ImageVector? = null
