package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorLine16: ImageVector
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
                moveTo(2f, 11.41f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.22f, -1.23f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1f, 11.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(8.48f)
                lineToRelative(-0.72f, 0.72f)
                curveToRelative(-0.1f, 0.1f, -0.2f, 0.2f, -0.32f, 0.28f)
                horizontalLineToRelative(6.06f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.09f)
                close()
                moveTo(11.09f, 2f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, 0.65f, 1.57f)
                lineTo(6.17f, 9.12f)
                arcToRelative(0.93f, 0.93f, 0f, false, true, -0.4f, 0.24f)
                lineTo(4.2f, 9.8f)
                lineToRelative(0.43f, -1.56f)
                curveToRelative(0.04f, -0.15f, 0.12f, -0.29f, 0.24f, -0.4f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 0.65f, -0.27f)
                close()
                moveToRelative(0f, -1f)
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
