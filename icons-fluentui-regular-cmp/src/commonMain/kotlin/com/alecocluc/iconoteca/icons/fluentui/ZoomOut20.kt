package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ZoomOut20: ImageVector
    get() {
        if (_ZoomOut20 != null) {
            return _ZoomOut20!!
        }
        _ZoomOut20 = ImageVector.Builder(
            name = "ZoomOut20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveTo(8.5f, 2f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 4.94f, 10.73f)
                lineToRelative(3.41f, 3.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.76f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-3.42f, -3.41f)
                arcTo(6.5f, 6.5f, 0f, true, true, 8.5f, 2f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
            }
        }.build()
        return _ZoomOut20!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomOut20: ImageVector? = null
