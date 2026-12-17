package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowLeft28: ImageVector
    get() {
        if (_ArrowLeft28 != null) {
            return _ArrowLeft28!!
        }
        _ArrowLeft28 = ImageVector.Builder(
            name = "ArrowLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.3f, 4.29f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineTo(6.33f, 13f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.33f)
                lineToRelative(7.37f, 7.29f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineToRelative(-8.93f, -8.82f)
                curveToRelative(-0.5f, -0.5f, -0.5f, -1.3f, 0f, -1.78f)
                lineToRelative(8.93f, -8.82f)
                close()
            }
        }.build()
        return _ArrowLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft28: ImageVector? = null
