package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellCenterSearch20: ImageVector
    get() {
        if (_TableCellCenterSearch20 != null) {
            return _TableCellCenterSearch20!!
        }
        _TableCellCenterSearch20 = ImageVector.Builder(
            name = "TableCellCenterSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(3.76f)
                curveToRelative(0.32f, -0.12f, 0.65f, -0.2f, 1f, -0.23f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.76f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8.97f, 13f)
                horizontalLineTo(12f)
                verticalLineToRelative(3f)
                horizontalLineTo(9.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(4.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(14.5f, 16f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineTo(14.64f)
                arcTo(1.5f, 1.5f, 0f, false, true, 14.5f, 16f)
                close()
                moveTo(13f, 8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8f)
                close()
                moveToRelative(-1f, -1f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(1f, -3f)
                horizontalLineTo(14.64f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                close()
                moveTo(4f, 7f)
                verticalLineTo(5.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.5f, 4f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0.5f, 10f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.3f, 15.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 4.5f, 17f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _TableCellCenterSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellCenterSearch20: ImageVector? = null
