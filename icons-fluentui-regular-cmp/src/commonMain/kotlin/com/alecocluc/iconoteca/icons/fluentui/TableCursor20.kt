package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCursor20: ImageVector
    get() {
        if (_TableCursor20 != null) {
            return _TableCursor20!!
        }
        _TableCursor20 = ImageVector.Builder(
            name = "TableCursor20",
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
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3.85f)
                lineToRelative(1f, 1f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(-13f, 9f)
                verticalLineTo(13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                close()
                moveTo(12f, 7f)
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
                moveToRelative(3f, 1f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(5.86f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, 0.35f)
                verticalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.3f)
                lineToRelative(2f, -2.65f)
                lineToRelative(3.5f, 0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.84f)
                lineToRelative(-6f, -5.94f)
                close()
            }
        }.build()
        return _TableCursor20!!
    }

@Suppress("ObjectPropertyName")
private var _TableCursor20: ImageVector? = null
