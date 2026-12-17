package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ColorLine16: ImageVector
    get() {
        if (_ColorLine16 != null) {
            return _ColorLine16!!
        }
        _ColorLine16 = ImageVector.Builder(
            name = "ColorLine16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.73f, 12.07f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.23f, 0.12f)
                lineToRelative(2.4f, -0.66f)
                arcToRelative(3.16f, 3.16f, 0f, false, false, 1.4f, -0.81f)
                lineToRelative(0.72f, -0.72f)
                horizontalLineToRelative(5.02f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 13.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.57f, 0.32f, -1.06f, 0.78f, -1.32f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0.95f, 1.89f)
                close()
                moveTo(11.08f, 1f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -1.35f, 0.56f)
                lineTo(4.17f, 7.12f)
                curveToRelative(-0.24f, 0.24f, -0.4f, 0.53f, -0.5f, 0.85f)
                lineToRelative(-0.65f, 2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.61f, 0.61f)
                lineToRelative(2.4f, -0.65f)
                curveToRelative(0.32f, -0.1f, 0.62f, -0.26f, 0.85f, -0.5f)
                lineToRelative(5.56f, -5.56f)
                arcTo(1.92f, 1.92f, 0f, false, false, 11.08f, 1f)
                close()
            }
        }.build()
        return _ColorLine16!!
    }

@Suppress("ObjectPropertyName")
private var _ColorLine16: ImageVector? = null
