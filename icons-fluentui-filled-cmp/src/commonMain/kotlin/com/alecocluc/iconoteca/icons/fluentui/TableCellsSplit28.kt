package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellsSplit28: ImageVector
    get() {
        if (_TableCellsSplit28 != null) {
            return _TableCellsSplit28!!
        }
        _TableCellsSplit28 = ImageVector.Builder(
            name = "TableCellsSplit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 7.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(-0.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(4.5f)
                close()
                moveTo(13f, 3f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(10f)
                verticalLineTo(3f)
                close()
                moveToRelative(1.5f, 22f)
                horizontalLineToRelative(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(14.5f)
                verticalLineTo(25f)
                close()
                moveTo(13f, 20.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(13f)
                verticalLineToRelative(-4.5f)
                close()
                moveTo(3f, 9f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(10f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                close()
                moveToRelative(10f, 1f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-8f)
                horizontalLineTo(13f)
                close()
            }
        }.build()
        return _TableCellsSplit28!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsSplit28: ImageVector? = null
