package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellsSplit24: ImageVector
    get() {
        if (_TableCellsSplit24 != null) {
            return _TableCellsSplit24!!
        }
        _TableCellsSplit24 = ImageVector.Builder(
            name = "TableCellsSplit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 10f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-4f)
                close()
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveTo(6.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(13.25f, 12f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(16.5f)
                close()
                moveToRelative(0f, -10.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(7f)
                verticalLineTo(6.25f)
                close()
                moveTo(4.5f, 16.5f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(11f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(0f, -1.5f)
                horizontalLineToRelative(15f)
                verticalLineTo(9f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _TableCellsSplit24!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsSplit24: ImageVector? = null
