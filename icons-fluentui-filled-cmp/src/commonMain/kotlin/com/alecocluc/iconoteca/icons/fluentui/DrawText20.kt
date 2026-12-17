package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrawText20: ImageVector
    get() {
        if (_DrawText20 != null) {
            return _DrawText20!!
        }
        _DrawText20 = ImageVector.Builder(
            name = "DrawText20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.14f, 10.5f)
                horizontalLineTo(6.86f)
                lineTo(8.5f, 5.82f)
                lineToRelative(1.64f, 4.68f)
                close()
                moveToRelative(0.53f, 1.5f)
                lineToRelative(0.33f, 0.94f)
                lineToRelative(1.17f, -1.17f)
                lineToRelative(-2.87f, -8.2f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, -1.6f, 0f)
                lineTo(4.04f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.42f, 0.5f)
                lineToRelative(0.87f, -2.5f)
                horizontalLineToRelative(4.34f)
                close()
                moveToRelative(5.14f, -2.45f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.38f, 1.5f)
                arcToRelative(0.92f, 0.92f, 0f, false, false, -0.02f, 0.14f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, -1.11f, -0.1f)
                curveToRelative(-0.07f, 0f, -0.1f, -0.1f, -0.07f, -0.17f)
                curveToRelative(0.18f, -0.35f, 0.24f, -1.07f, -0.4f, -1.33f)
                curveToRelative(-0.86f, -0.35f, -1.98f, 0.13f, -2.86f, 0.5f)
                curveToRelative(-0.37f, 0.15f, -0.7f, 0.29f, -0.95f, 0.34f)
                curveToRelative(-0.38f, 0.09f, -0.84f, -0.06f, -1.21f, -0.24f)
                curveToRelative(-0.21f, -0.11f, -0.48f, 0.08f, -0.36f, 0.28f)
                curveToRelative(0.22f, 0.37f, 0.61f, 0.74f, 1.32f, 0.83f)
                curveToRelative(0.82f, 0.1f, 1.4f, -0.16f, 1.98f, -0.41f)
                curveToRelative(0.4f, -0.18f, 0.8f, -0.36f, 1.3f, -0.43f)
                curveToRelative(0.08f, -0.01f, 0.14f, 0.09f, 0.11f, 0.17f)
                curveToRelative(-0.15f, 0.35f, -0.13f, 0.9f, 0.32f, 1.24f)
                curveToRelative(0.52f, 0.4f, 2.19f, 0.51f, 3.31f, 0.19f)
                lineToRelative(1.22f, -0.31f)
                curveToRelative(0.39f, -0.1f, 0.74f, -0.3f, 1.02f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _DrawText20!!
    }

@Suppress("ObjectPropertyName")
private var _DrawText20: ImageVector? = null
