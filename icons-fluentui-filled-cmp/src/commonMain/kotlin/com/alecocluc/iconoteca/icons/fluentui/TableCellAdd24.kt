package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellAdd24: ImageVector
    get() {
        if (_TableCellAdd24 != null) {
            return _TableCellAdd24!!
        }
        _TableCellAdd24 = ImageVector.Builder(
            name = "TableCellAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(11f, 17.5f)
                curveToRelative(0f, 1.75f, 0.69f, 3.33f, 1.81f, 4.5f)
                horizontalLineToRelative(-2.56f)
                curveTo(9.01f, 22f, 8f, 21f, 8f, 19.75f)
                verticalLineTo(17.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(6.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(-11f, 2f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 16f, 2f, 15f, 2f, 13.75f)
                verticalLineToRelative(-3.5f)
                curveTo(2f, 9.01f, 3f, 8f, 4.25f, 8f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(9.5f, -4.82f)
                arcTo(6.5f, 6.5f, 0f, false, false, 11.18f, 16f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3.18f)
                close()
                moveTo(19.75f, 8f)
                curveTo(20.99f, 8f, 22f, 9f, 22f, 10.25f)
                verticalLineToRelative(2.56f)
                arcTo(6.48f, 6.48f, 0f, false, false, 17.5f, 11f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.25f)
                close()
                moveToRelative(-6f, -6f)
                curveTo(14.99f, 2f, 16f, 3f, 16f, 4.25f)
                verticalLineTo(6.5f)
                horizontalLineTo(8f)
                verticalLineTo(4.25f)
                curveTo(8f, 3.01f, 9f, 2f, 10.25f, 2f)
                horizontalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _TableCellAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellAdd24: ImageVector? = null
