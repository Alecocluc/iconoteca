package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookmarkOff20: ImageVector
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
                moveToRelative(16f, 16.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4f, 4.71f)
                verticalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, 0.4f)
                lineToRelative(5.2f, -3.78f)
                lineToRelative(5.2f, 3.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, -0.4f)
                verticalLineToRelative(-0.8f)
                close()
                moveToRelative(0f, -12.2f)
                verticalLineToRelative(9.38f)
                lineTo(4.8f, 2.68f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 4.5f)
                close()
            }
        }.build()
        return _BookmarkOff20!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkOff20: ImageVector? = null
