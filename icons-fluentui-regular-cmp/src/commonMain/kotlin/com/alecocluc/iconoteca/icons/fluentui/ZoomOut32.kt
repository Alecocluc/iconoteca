package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ZoomOut32: ImageVector
    get() {
        if (_ZoomOut32 != null) {
            return _ZoomOut32!!
        }
        _ZoomOut32 = ImageVector.Builder(
            name = "ZoomOut32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 12.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(11f)
                close()
                moveTo(13.5f, 2f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, 8.79f, 18.92f)
                lineToRelative(0.02f, -0.03f)
                lineToRelative(6.4f, 6.4f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.42f)
                lineToRelative(-6.4f, -6.4f)
                arcTo(11.5f, 11.5f, 0f, true, true, 13.5f, 2f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, 0f, 19f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 0f, -19f)
                close()
            }
        }.build()
        return _ZoomOut32!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomOut32: ImageVector? = null
