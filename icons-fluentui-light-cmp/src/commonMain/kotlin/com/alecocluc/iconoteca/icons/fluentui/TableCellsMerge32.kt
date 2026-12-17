package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TableCellsMerge32: ImageVector
    get() {
        if (_TableCellsMerge32 != null) {
            return _TableCellsMerge32!!
        }
        _TableCellsMerge32 = ImageVector.Builder(
            name = "TableCellsMerge32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(4f, 24.5f)
                verticalLineTo(24f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(0.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-17f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 24.5f)
                close()
                moveTo(4f, 23f)
                verticalLineTo(9f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(14f)
                horizontalLineTo(4f)
                close()
                moveTo(28f, 8f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 4f)
                horizontalLineToRelative(17f)
                arcTo(3.5f, 3.5f, 0f, false, true, 28f, 7.5f)
                verticalLineTo(8f)
                close()
                moveToRelative(-4.7f, 8.5f)
                horizontalLineTo(8.7f)
                lineToRelative(2.65f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(8.71f, 15.5f)
                horizontalLineToRelative(14.58f)
                lineToRelative(-2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2.64f, -2.65f)
                close()
            }
        }.build()
        return _TableCellsMerge32!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsMerge32: ImageVector? = null
