package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TableCellsSplit32: ImageVector
    get() {
        if (_TableCellsSplit32 != null) {
            return _TableCellsSplit32!!
        }
        _TableCellsSplit32 = ImageVector.Builder(
            name = "TableCellsSplit32",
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
                moveToRelative(9f, 25f)
                verticalLineToRelative(-4f)
                horizontalLineTo(28f)
                verticalLineToRelative(0.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(-1f, -4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-8f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 24.5f)
                verticalLineTo(24f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(0.5f, -1f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(14f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-0.5f, -19f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 4f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(1f, 4f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                arcTo(3.5f, 3.5f, 0f, false, true, 28f, 7.5f)
                verticalLineTo(8f)
                horizontalLineTo(16.5f)
                close()
                moveToRelative(-0.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _TableCellsSplit32!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsSplit32: ImageVector? = null
