package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellEdit28: ImageVector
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
                horizontalLineToRelative(16.5f)
                curveToRelative(0.86f, 0f, 1.63f, 0.4f, 2.14f, 1.02f)
                curveToRelative(-0.57f, 0.05f, -1.12f, 0.26f, -1.6f, 0.6f)
                arcToRelative(1.24f, 1.24f, 0f, false, false, -0.54f, -0.12f)
                horizontalLineTo(18f)
                verticalLineToRelative(4.86f)
                lineToRelative(-1.5f, 1.5f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(4.36f)
                lineToRelative(-1.37f, 1.36f)
                lineToRelative(-0.13f, 0.14f)
                horizontalLineTo(5.75f)
                close()
                moveTo(4.5f, 16.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(10f)
                verticalLineToRelative(-7f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(18.6f, -4.58f)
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
