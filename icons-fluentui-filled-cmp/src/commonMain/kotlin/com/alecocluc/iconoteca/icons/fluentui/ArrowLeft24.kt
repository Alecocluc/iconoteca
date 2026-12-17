package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowLeft24: ImageVector
    get() {
        if (_ArrowLeft24 != null) {
            return _ArrowLeft24!!
        }
        _ArrowLeft24 = ImageVector.Builder(
            name = "ArrowLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.3f, 19.72f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.43f)
                lineTo(6.33f, 13f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(6.33f)
                lineToRelative(5.37f, -5.28f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineToRelative(-6.93f, 6.82f)
                curveToRelative(-0.5f, 0.5f, -0.5f, 1.3f, 0f, 1.78f)
                lineToRelative(6.92f, 6.83f)
                close()
            }
        }.build()
        return _ArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft24: ImageVector? = null
