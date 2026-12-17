package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellsMerge16: ImageVector
    get() {
        if (_TableCellsMerge16 != null) {
            return _TableCellsMerge16!!
        }
        _TableCellsMerge16 = ImageVector.Builder(
            name = "TableCellsMerge16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 2f)
                horizontalLineToRelative(11.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, -2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(2f, 11f)
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(6f)
                horizontalLineTo(2f)
                close()
                moveToRelative(4.35f, -4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.64f, -0.65f)
                horizontalLineToRelative(4.58f)
                lineToRelative(-0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.64f, 0.65f)
                horizontalLineTo(5.71f)
                lineToRelative(0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(7.6f, 5.85f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, -2f)
                horizontalLineToRelative(11.9f)
                close()
            }
        }.build()
        return _TableCellsMerge16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsMerge16: ImageVector? = null
