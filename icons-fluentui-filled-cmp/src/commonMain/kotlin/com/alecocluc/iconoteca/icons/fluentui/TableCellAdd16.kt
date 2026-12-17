package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellAdd16: ImageVector
    get() {
        if (_TableCellAdd16 != null) {
            return _TableCellAdd16!!
        }
        _TableCellAdd16 = ImageVector.Builder(
            name = "TableCellAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-5.48f, 5f)
                curveToRelative(0.1f, 1.13f, 0.55f, 2.17f, 1.24f, 3f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 13.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.02f)
                close()
                moveToRelative(5.48f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(4f, 11f)
                horizontalLineTo(2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-3f)
                curveTo(1f, 5.67f, 1.67f, 5f, 2.5f, 5f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(7f, -4.98f)
                arcTo(5.5f, 5.5f, 0f, false, false, 6.02f, 11f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.02f)
                close()
                moveTo(13.5f, 5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.76f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -3f, -1.24f)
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
        return _TableCellAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellAdd16: ImageVector? = null
