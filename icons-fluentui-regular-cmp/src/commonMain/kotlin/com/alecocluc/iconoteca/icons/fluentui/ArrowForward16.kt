package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForward16: ImageVector
    get() {
        if (_ArrowForward16 != null) {
            return _ArrowForward16!!
        }
        _ArrowForward16 = ImageVector.Builder(
            name = "ArrowForward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.65f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(12.29f, 7f)
                horizontalLineTo(7.5f)
                arcTo(5.5f, 5.5f, 0f, false, false, 2f, 12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 8f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-2.65f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
            }
        }.build()
        return _ArrowForward16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward16: ImageVector? = null
