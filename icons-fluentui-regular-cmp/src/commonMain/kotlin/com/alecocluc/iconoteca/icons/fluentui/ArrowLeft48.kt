package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowLeft48: ImageVector
    get() {
        if (_ArrowLeft48 != null) {
            return _ArrowLeft48!!
        }
        _ArrowLeft48 = ImageVector.Builder(
            name = "ArrowLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 24f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(10.3f)
                lineToRelative(12.83f, 12.6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, 1.8f)
                lineTo(6.4f, 24.9f)
                lineToRelative(-0.03f, -0.02f)
                arcToRelative(1.24f, 1.24f, 0f, false, true, 0.04f, -1.8f)
                lineTo(21.37f, 8.36f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, 1.78f)
                lineTo(10.3f, 22.75f)
                horizontalLineToRelative(32.45f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
            }
        }.build()
        return _ArrowLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft48: ImageVector? = null
