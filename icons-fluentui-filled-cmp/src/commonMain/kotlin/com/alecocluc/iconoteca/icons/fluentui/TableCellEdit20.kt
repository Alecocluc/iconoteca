package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellEdit20: ImageVector
    get() {
        if (_TableCellEdit20 != null) {
            return _TableCellEdit20!!
        }
        _TableCellEdit20 = ImageVector.Builder(
            name = "TableCellEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 13f)
                horizontalLineToRelative(1.98f)
                curveToRelative(0.1f, -0.12f, 0.19f, -0.23f, 0.3f, -0.33f)
                lineTo(12f, 10.94f)
                verticalLineTo(7f)
                horizontalLineTo(8f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(7.1f, -5.16f)
                curveToRelative(0.26f, -0.26f, 0.55f, -0.45f, 0.86f, -0.6f)
                arcTo(2f, 2f, 0f, false, false, 15f, 7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.94f)
                lineToRelative(2.1f, -2.1f)
                close()
                moveTo(5f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineTo(5f)
                close()
                moveToRelative(10.8f, -4.45f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _TableCellEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellEdit20: ImageVector? = null
