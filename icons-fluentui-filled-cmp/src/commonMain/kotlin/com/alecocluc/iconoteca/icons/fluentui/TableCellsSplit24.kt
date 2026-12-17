package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellsSplit24: ImageVector
    get() {
        if (_TableCellsSplit24 != null) {
            return _TableCellsSplit24!!
        }
        _TableCellsSplit24 = ImageVector.Builder(
            name = "TableCellsSplit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                close()
                moveTo(21f, 7f)
                verticalLineToRelative(-0.75f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(4f)
                horizontalLineTo(21f)
                close()
                moveToRelative(-8.5f, 14f)
                horizontalLineToRelative(5.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(17f)
                horizontalLineToRelative(-8.5f)
                verticalLineToRelative(4f)
                close()
                moveTo(3f, 8.5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-7f)
                horizontalLineTo(3f)
                close()
                moveToRelative(9.5f, 1.5f)
                verticalLineToRelative(4f)
                horizontalLineTo(11f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1.5f)
                close()
                moveTo(3f, 17.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                close()
            }
        }.build()
        return _TableCellsSplit24!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsSplit24: ImageVector? = null
