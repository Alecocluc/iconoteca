package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellsSplit28: ImageVector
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
                moveTo(13f, 10f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-8f)
                horizontalLineTo(13f)
                close()
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(20.5f, 0f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(13f, 7.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(13f)
                close()
                moveTo(4.5f, 19f)
                horizontalLineToRelative(19f)
                verticalLineTo(9f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(10f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _TableCellsSplit28!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsSplit28: ImageVector? = null
