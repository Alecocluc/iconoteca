package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRight20: ImageVector
    get() {
        if (_ArrowRight20 != null) {
            return _ArrowRight20!!
        }
        _ArrowRight20 = ImageVector.Builder(
            name = "ArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.84f, 3.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.68f, 0.74f)
                lineToRelative(6.17f, 5.63f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13.83f)
                lineToRelative(-6.17f, 5.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.68f, 0.74f)
                lineToRelative(6.91f, -6.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.1f)
                lineToRelative(-6.91f, -6.32f)
                close()
            }
        }.build()
        return _ArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight20: ImageVector? = null
