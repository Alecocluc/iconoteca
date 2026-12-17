package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellsMerge28: ImageVector
    get() {
        if (_TableCellsMerge28 != null) {
            return _TableCellsMerge28!!
        }
        _TableCellsMerge28 = ImageVector.Builder(
            name = "TableCellsMerge28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(-0.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(6.75f)
                close()
                moveTo(25f, 9f)
                horizontalLineTo(3f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(22f)
                verticalLineTo(9f)
                close()
                moveToRelative(-6.42f, 4.25f)
                lineToRelative(-0.89f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.12f, -1f)
                lineToRelative(2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.01f, 0.99f)
                lineToRelative(-2f, 2.26f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.13f, -1f)
                lineToRelative(0.89f, -1f)
                horizontalLineTo(9.42f)
                lineToRelative(0.9f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 1f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1f)
                lineToRelative(2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.12f, 1f)
                lineToRelative(-0.89f, 1f)
                horizontalLineToRelative(9.16f)
                close()
                moveTo(25f, 20.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineToRelative(-0.75f)
                close()
            }
        }.build()
        return _TableCellsMerge28!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsMerge28: ImageVector? = null
