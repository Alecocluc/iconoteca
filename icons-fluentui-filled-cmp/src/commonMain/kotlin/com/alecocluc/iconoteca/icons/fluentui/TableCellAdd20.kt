package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellAdd20: ImageVector
    get() {
        if (_TableCellAdd20 != null) {
            return _TableCellAdd20!!
        }
        _TableCellAdd20 = ImageVector.Builder(
            name = "TableCellAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-5.48f, 4f)
                arcToRelative(5.56f, 5.56f, 0f, false, false, 1.24f, 4f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.02f)
                close()
                moveToRelative(5.48f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(6f, 13f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(7f, -3.8f)
                arcTo(5.5f, 5.5f, 0f, false, false, 9.2f, 13f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2.2f)
                close()
                moveTo(16f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1.26f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -4f, -1.24f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-5f, -5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _TableCellAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellAdd20: ImageVector? = null
