package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCopy20: ImageVector
    get() {
        if (_TableCopy20 != null) {
            return _TableCopy20!!
        }
        _TableCopy20 = ImageVector.Builder(
            name = "TableCopy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                verticalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(6.24f)
                arcTo(3f, 3f, 0f, false, true, 12f, 17f)
                horizontalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, -2.24f)
                verticalLineTo(6f)
                close()
                moveToRelative(10f, -3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6.15f)
                arcTo(3f, 3f, 0f, false, true, 14f, 15f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 2.85f, -3f)
                horizontalLineTo(14f)
                close()
                moveToRelative(-8f, 8f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 1.99f, -1.8f)
                lineTo(16f, 12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(6f, 8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(8f, 4f)
                lineToRelative(-0.2f, 0.01f)
                arcTo(2f, 2f, 0f, false, false, 6f, 6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                close()
                moveToRelative(2f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _TableCopy20!!
    }

@Suppress("ObjectPropertyName")
private var _TableCopy20: ImageVector? = null
