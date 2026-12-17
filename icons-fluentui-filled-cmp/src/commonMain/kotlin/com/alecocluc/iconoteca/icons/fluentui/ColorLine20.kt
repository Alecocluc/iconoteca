package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ColorLine20: ImageVector
    get() {
        if (_ColorLine20 != null) {
            return _ColorLine20!!
        }
        _ColorLine20 = ImageVector.Builder(
            name = "ColorLine20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.24f, 2.54f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, -3.07f, 0.13f)
                lineTo(6.21f, 8.66f)
                lineToRelative(-0.11f, 0.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.28f, 0.56f)
                lineToRelative(-0.8f, 3.08f)
                lineToRelative(-0.01f, 0.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.62f, 0.53f)
                lineToRelative(3.08f, -0.76f)
                lineToRelative(0.16f, -0.05f)
                curveToRelative(0.2f, -0.08f, 0.4f, -0.2f, 0.55f, -0.35f)
                lineToRelative(5.96f, -6f)
                lineToRelative(0.12f, -0.12f)
                curveToRelative(0.72f, -0.85f, 0.72f, -2.1f, 0f, -2.95f)
                lineToRelative(-0.13f, -0.14f)
                lineToRelative(-0.13f, -0.12f)
                close()
                moveTo(4.1f, 12f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5.3f)
                lineToRelative(-0.57f, 0.57f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.92f, 0.59f)
                horizontalLineTo(9.2f)
                lineToRelative(-0.21f, 0.07f)
                lineToRelative(-3.11f, 0.77f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 12.4f)
                verticalLineToRelative(-0.04f)
                lineToRelative(0.04f, -0.16f)
                lineToRelative(0.05f, -0.21f)
                close()
            }
        }.build()
        return _ColorLine20!!
    }

@Suppress("ObjectPropertyName")
private var _ColorLine20: ImageVector? = null
