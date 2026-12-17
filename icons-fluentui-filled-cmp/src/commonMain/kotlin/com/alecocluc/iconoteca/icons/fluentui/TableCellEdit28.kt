package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellEdit28: ImageVector
    get() {
        if (_TableCellEdit28 != null) {
            return _TableCellEdit28!!
        }
        _TableCellEdit28 = ImageVector.Builder(
            name = "TableCellEdit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 19f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 16.25f)
                verticalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 9f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(10f)
                horizontalLineTo(5.75f)
                close()
                moveTo(11f, 19f)
                horizontalLineToRelative(3.36f)
                lineToRelative(0.13f, -0.14f)
                lineToRelative(2.51f, -2.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(10f)
                close()
                moveTo(22.25f, 9f)
                curveToRelative(0.86f, 0f, 1.63f, 0.4f, 2.14f, 1.02f)
                curveToRelative(-0.73f, 0.07f, -1.44f, 0.39f, -2f, 0.94f)
                lineToRelative(-3.89f, 3.9f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.75f)
                close()
                moveToRelative(0.85f, 2.67f)
                lineToRelative(-7.9f, 7.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(7.9f, -7.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _TableCellEdit28!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellEdit28: ImageVector? = null
