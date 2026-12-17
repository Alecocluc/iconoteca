package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellEdit16: ImageVector
    get() {
        if (_TableCellEdit16 != null) {
            return _TableCellEdit16!!
        }
        _TableCellEdit16 = ImageVector.Builder(
            name = "TableCellEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.94f, 5f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(3.98f)
                curveToRelative(-0.23f, 0.3f, -0.41f, 0.65f, -0.52f, 1.02f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-3f)
                curveTo(2f, 5.67f, 2.67f, 5f, 3.5f, 5f)
                horizontalLineToRelative(7.44f)
                close()
                moveTo(3f, 9.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(3.98f, 0.88f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _TableCellEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellEdit16: ImageVector? = null
