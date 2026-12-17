package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRight24: ImageVector
    get() {
        if (_ArrowRight24 != null) {
            return _ArrowRight24!!
        }
        _ArrowRight24 = ImageVector.Builder(
            name = "ArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.7f, 4.28f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.43f)
                lineTo(17.67f, 11f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(13.66f)
                lineToRelative(-5.36f, 5.28f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 1.43f)
                lineToRelative(6.93f, -6.82f)
                curveToRelative(0.5f, -0.5f, 0.5f, -1.3f, 0f, -1.78f)
                lineTo(13.7f, 4.28f)
                close()
            }
        }.build()
        return _ArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight24: ImageVector? = null
