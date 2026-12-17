package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellCenter28: ImageVector
    get() {
        if (_TableCellCenter28 != null) {
            return _TableCellCenter28!!
        }
        _TableCellCenter28 = ImageVector.Builder(
            name = "TableCellCenter28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(4.5f, 18.5f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(5f, -1.5f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(1.5f, 1.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(7.5f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(5f, -1.5f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(0f, -10.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineTo(6.75f)
                close()
                moveTo(17f, 4.5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-7.5f, 0f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _TableCellCenter28!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellCenter28: ImageVector? = null
