package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellCross16: ImageVector
    get() {
        if (_TableCellCross16 != null) {
            return _TableCellCross16!!
        }
        _TableCellCross16 = ImageVector.Builder(
            name = "TableCellCross16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 13.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 13.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(4f, 11f)
                horizontalLineTo(2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-3f)
                curveTo(1f, 5.67f, 1.67f, 5f, 2.5f, 5f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(2.5f, -6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(12f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.5f)
                close()
                moveToRelative(-4f, -4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(4f)
                horizontalLineTo(5f)
                verticalLineTo(2.5f)
                curveTo(5f, 1.67f, 5.67f, 1f, 6.5f, 1f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _TableCellCross16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellCross16: ImageVector? = null
