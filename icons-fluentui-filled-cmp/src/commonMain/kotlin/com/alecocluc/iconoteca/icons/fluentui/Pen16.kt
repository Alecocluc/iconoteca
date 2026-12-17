package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pen16: ImageVector
    get() {
        if (_Pen16 != null) {
            return _Pen16!!
        }
        _Pen16 = ImageVector.Builder(
            name = "Pen16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.73f, 2.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 2.71f, 2.7f)
                lineToRelative(-0.73f, 0.74f)
                lineToRelative(0.26f, 0.26f)
                curveToRelative(0.68f, 0.69f, 0.68f, 1.8f, 0f, 2.48f)
                lineToRelative(-1.12f, 1.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.11f, -1.12f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineTo(12f, 6.71f)
                lineToRelative(-5.95f, 5.95f)
                curveToRelative(-0.19f, 0.18f, -0.4f, 0.32f, -0.65f, 0.4f)
                lineToRelative(-2.74f, 0.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.91f, -2.74f)
                curveToRelative(0.08f, -0.24f, 0.22f, -0.46f, 0.4f, -0.65f)
                lineToRelative(7.4f, -7.39f)
                close()
            }
        }.build()
        return _Pen16!!
    }

@Suppress("ObjectPropertyName")
private var _Pen16: ImageVector? = null
