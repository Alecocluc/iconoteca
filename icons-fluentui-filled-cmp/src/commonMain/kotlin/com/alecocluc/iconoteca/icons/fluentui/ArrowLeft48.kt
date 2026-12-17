package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowLeft48: ImageVector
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
                moveTo(44.25f, 24f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(10.91f)
                lineToRelative(12.4f, 12.18f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.11f, 2.14f)
                lineToRelative(-15f, -14.75f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, -0.02f, -0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.04f, -2.14f)
                lineTo(21.2f, 8.18f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.1f, 2.14f)
                lineTo(10.91f, 22.5f)
                horizontalLineToRelative(31.84f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _ArrowLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft48: ImageVector? = null
