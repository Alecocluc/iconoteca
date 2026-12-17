package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Star28: ImageVector
    get() {
        if (_Star28 != null) {
            return _Star28!!
        }
        _Star28 = ImageVector.Builder(
            name = "Star28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.7f, 3.9f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 2.6f, 0f)
                lineTo(18f, 9.37f)
                lineToRelative(6.01f, 0.87f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 0.8f, 2.48f)
                lineToRelative(-4.35f, 4.24f)
                lineToRelative(1.03f, 6f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, 1.52f)
                lineTo(14f, 21.64f)
                lineToRelative(-5.38f, 2.83f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -2.1f, -1.52f)
                lineToRelative(1.02f, -6f)
                lineToRelative(-4.35f, -4.24f)
                curveToRelative(-0.86f, -0.84f, -0.39f, -2.3f, 0.8f, -2.48f)
                lineToRelative(6.02f, -0.87f)
                lineToRelative(2.7f, -5.45f)
                close()
                moveToRelative(1.3f, 0.76f)
                lineToRelative(-2.66f, 5.39f)
                curveToRelative(-0.2f, 0.43f, -0.62f, 0.72f, -1.09f, 0.8f)
                lineToRelative(-5.94f, 0.85f)
                lineToRelative(4.3f, 4.2f)
                curveToRelative(0.34f, 0.33f, 0.5f, 0.8f, 0.42f, 1.28f)
                lineTo(8f, 23.1f)
                lineToRelative(5.32f, -2.8f)
                curveToRelative(0.42f, -0.22f, 0.92f, -0.22f, 1.35f, 0f)
                lineToRelative(5.31f, 2.8f)
                lineToRelative(-1.01f, -5.92f)
                curveToRelative(-0.08f, -0.47f, 0.07f, -0.95f, 0.41f, -1.28f)
                lineToRelative(4.3f, -4.2f)
                lineToRelative(-5.94f, -0.86f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -1.1f, -0.8f)
                lineTo(14f, 4.67f)
                close()
            }
        }.build()
        return _Star28!!
    }

@Suppress("ObjectPropertyName")
private var _Star28: ImageVector? = null
