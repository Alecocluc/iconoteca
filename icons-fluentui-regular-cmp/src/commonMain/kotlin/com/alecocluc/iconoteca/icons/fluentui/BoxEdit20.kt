package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoxEdit20: ImageVector
    get() {
        if (_BoxEdit20 != null) {
            return _BoxEdit20!!
        }
        _BoxEdit20 = ImageVector.Builder(
            name = "BoxEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.3f, 2.48f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-5.76f, 2.3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 6.18f)
                verticalLineToRelative(7.64f)
                curveToRelative(0f, 0.62f, 0.37f, 1.17f, 0.94f, 1.4f)
                lineToRelative(5.76f, 2.3f)
                lineToRelative(0.36f, 0.12f)
                lineToRelative(0.24f, -0.97f)
                arcToRelative(2.53f, 2.53f, 0f, false, true, -0.23f, -0.08f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.31f, -0.47f)
                verticalLineTo(6.24f)
                lineToRelative(6.5f, 2.6f)
                verticalLineToRelative(7.08f)
                curveToRelative(0.16f, -0.47f, 0.42f, -0.9f, 0.77f, -1.25f)
                lineToRelative(0.23f, -0.23f)
                verticalLineToRelative(-5.6f)
                lineToRelative(6.5f, -2.6f)
                verticalLineTo(9f)
                curveToRelative(0.34f, -0.01f, 0.68f, 0.03f, 1f, 0.13f)
                verticalLineTo(6.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.94f, -1.4f)
                lineToRelative(-5.76f, -2.3f)
                close()
                moveToRelative(-2.23f, 0.93f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.86f, 0f)
                lineToRelative(5.22f, 2.09f)
                lineToRelative(-2.27f, 0.91f)
                lineToRelative(-6.16f, -2.46f)
                lineToRelative(1.35f, -0.54f)
                close()
                moveToRelative(-2.7f, 1.08f)
                lineToRelative(6.16f, 2.46f)
                lineTo(10f, 7.96f)
                lineTo(3.85f, 5.5f)
                lineToRelative(2.53f, -1.01f)
                close()
                moveToRelative(4.61f, 10.89f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _BoxEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _BoxEdit20: ImageVector? = null
