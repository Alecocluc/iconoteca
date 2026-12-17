package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pin20: ImageVector
    get() {
        if (_Pin20 != null) {
            return _Pin20!!
        }
        _Pin20 = ImageVector.Builder(
            name = "Pin20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.33f, 2.62f)
                arcToRelative(2f, 2f, 0f, false, false, -3.2f, 0.52f)
                lineTo(8.38f, 6.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.78f, 0.72f)
                lineTo(4f, 8.75f)
                arcToRelative(1f, 1f, 0f, false, false, -0.33f, 1.64f)
                lineToRelative(2.61f, 2.6f)
                lineTo(3f, 16.3f)
                verticalLineToRelative(0.7f)
                horizontalLineToRelative(0.7f)
                lineTo(7f, 13.72f)
                lineToRelative(2.61f, 2.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.64f, -0.33f)
                lineToRelative(1.43f, -3.59f)
                curveToRelative(0.14f, -0.34f, 0.4f, -0.62f, 0.72f, -0.78f)
                lineToRelative(3.46f, -1.73f)
                arcToRelative(2f, 2f, 0f, false, false, 0.52f, -3.2f)
                lineToRelative(-4.05f, -4.06f)
                close()
            }
        }.build()
        return _Pin20!!
    }

@Suppress("ObjectPropertyName")
private var _Pin20: ImageVector? = null
