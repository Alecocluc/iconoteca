package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellAdd16: ImageVector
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
                moveTo(9.25f, 1f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(0.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.02f, -0.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.73f, -0.59f)
                horizontalLineTo(6f)
                verticalLineToRelative(7.25f)
                curveToRelative(0f, 0.36f, 0.25f, 0.66f, 0.6f, 0.73f)
                curveToRelative(0.18f, 0.37f, 0.4f, 0.7f, 0.66f, 1.02f)
                horizontalLineToRelative(-0.51f)
                curveTo(5.78f, 15f, 5f, 14.22f, 5f, 13.25f)
                verticalLineTo(11f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 11f, 1f, 10.22f, 1f, 9.25f)
                verticalLineToRelative(-2.5f)
                curveTo(1f, 5.78f, 1.78f, 5f, 2.75f, 5f)
                horizontalLineTo(5f)
                verticalLineTo(2.75f)
                curveTo(5f, 1.78f, 5.78f, 1f, 6.75f, 1f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(2.25f, 8f)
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
                moveTo(2.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9.25f, 2f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _TableCellAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellAdd16: ImageVector? = null
