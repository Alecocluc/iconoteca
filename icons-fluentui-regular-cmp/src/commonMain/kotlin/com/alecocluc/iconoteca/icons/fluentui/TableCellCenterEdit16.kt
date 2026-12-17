package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellCenterEdit16: ImageVector
    get() {
        if (_TableCellCenterEdit16 != null) {
            return _TableCellCenterEdit16!!
        }
        _TableCellCenterEdit16 = ImageVector.Builder(
            name = "TableCellCenterEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(6f)
                curveToRelative(-0.34f, 0.02f, -0.68f, 0.1f, -1f, 0.23f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.94f)
                lineTo(7.94f, 11f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(0.48f)
                lineToRelative(-0.05f, 0.16f)
                lineToRelative(-0.2f, 0.84f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(5f, 11f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                close()
                moveToRelative(1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                close()
                moveTo(5f, 3f)
                horizontalLineToRelative(-0.5f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                close()
                moveToRelative(8f, 2f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-5.02f, 7.38f)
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
        return _TableCellCenterEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellCenterEdit16: ImageVector? = null
