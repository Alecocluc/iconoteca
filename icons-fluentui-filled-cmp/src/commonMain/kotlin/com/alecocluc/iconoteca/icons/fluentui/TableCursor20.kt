package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCursor20: ImageVector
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
                moveTo(13.56f, 9.44f)
                lineTo(16.15f, 12f)
                horizontalLineTo(17f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(1.08f)
                curveToRelative(0.2f, 0.08f, 0.4f, 0.2f, 0.56f, 0.36f)
                close()
                moveTo(11f, 17f)
                verticalLineToRelative(-4f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(0.93f, -7.88f)
                lineToRelative(0.07f, -0.03f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.6f, 0.37f, -1.15f, 0.93f, -1.38f)
                close()
                moveTo(7f, 12f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-4f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(13f)
                close()
                moveToRelative(10f, -6f)
                horizontalLineToRelative(4f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineTo(13f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-1f, -4f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                close()
                moveTo(7f, 3f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineTo(7f)
                close()
                moveToRelative(5.86f, 7.15f)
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
