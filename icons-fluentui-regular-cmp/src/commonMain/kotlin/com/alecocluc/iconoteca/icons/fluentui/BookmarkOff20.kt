package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookmarkOff20: ImageVector
    get() {
        if (_BookmarkOff20 != null) {
            return _BookmarkOff20!!
        }
        _BookmarkOff20 = ImageVector.Builder(
            name = "BookmarkOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.7f)
                lineTo(2.15f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(16f, 16.71f)
                verticalLineToRelative(0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(10f, 14.12f)
                lineTo(4.8f, 17.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                verticalLineTo(4.7f)
                close()
                moveToRelative(11f, 11f)
                lineTo(5f, 5.7f)
                verticalLineToRelative(10.82f)
                lineToRelative(4.7f, -3.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0f)
                lineToRelative(4.7f, 3.42f)
                verticalLineToRelative(-0.81f)
                close()
                moveToRelative(0f, -11.2f)
                verticalLineToRelative(8.38f)
                lineToRelative(1f, 1f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.7f, 0.67f)
                lineToRelative(0.7f, 0.71f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1f, -0.38f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _BookmarkOff20!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkOff20: ImageVector? = null
