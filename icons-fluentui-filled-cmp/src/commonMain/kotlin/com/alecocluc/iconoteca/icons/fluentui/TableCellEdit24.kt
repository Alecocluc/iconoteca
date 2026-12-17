package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellEdit24: ImageVector
    get() {
        if (_TableCellEdit24 != null) {
            return _TableCellEdit24!!
        }
        _TableCellEdit24 = ImageVector.Builder(
            name = "TableCellEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 6.5f)
                curveTo(4.01f, 6.5f, 3f, 7.5f, 3f, 8.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(8f)
                verticalLineToRelative(-9f)
                horizontalLineTo(5.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.49f, 14.86f)
                curveToRelative(-0.2f, 0.2f, -0.37f, 0.41f, -0.51f, 0.64f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6.35f)
                lineToRelative(-2.01f, 2.01f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.72f, 8f)
                horizontalLineToRelative(0.15f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.12f, -1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(4.85f)
                lineToRelative(2.4f, -2.39f)
                arcTo(3.28f, 3.28f, 0f, false, true, 20.7f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.72f, 9f)
                curveToRelative(-0.6f, 0f, -1.18f, 0.22f, -1.62f, 0.67f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.71f, 1.25f)
                lineToRelative(-0.46f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.52f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcTo(2.29f, 2.29f, 0f, false, false, 20.72f, 9f)
                close()
            }
        }.build()
        return _TableCellEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellEdit24: ImageVector? = null
