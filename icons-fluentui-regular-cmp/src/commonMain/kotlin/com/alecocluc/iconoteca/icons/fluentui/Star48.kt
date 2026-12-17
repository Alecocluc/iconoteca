package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Star48: ImageVector
    get() {
        if (_Star48 != null) {
            return _Star48!!
        }
        _Star48 = ImageVector.Builder(
            name = "Star48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.8f, 6.09f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, 4.4f, 0f)
                lineToRelative(4.85f, 9.83f)
                lineToRelative(10.85f, 1.57f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, 1.36f, 4.18f)
                lineToRelative(-7.85f, 7.66f)
                lineToRelative(1.85f, 10.8f)
                curveToRelative(0.34f, 2f, -1.76f, 3.53f, -3.56f, 2.59f)
                lineToRelative(-9.7f, -5.1f)
                lineToRelative(-9.7f, 5.1f)
                curveToRelative(-1.8f, 0.94f, -3.9f, -0.59f, -3.56f, -2.59f)
                lineToRelative(1.85f, -10.8f)
                lineToRelative(-7.85f, -7.66f)
                arcTo(2.45f, 2.45f, 0f, false, true, 6.1f, 17.5f)
                lineToRelative(10.85f, -1.57f)
                lineToRelative(4.85f, -9.83f)
                close()
                moveToRelative(2.2f, 1.2f)
                lineToRelative(-4.82f, 9.76f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, -1.84f, 1.34f)
                lineTo(6.56f, 19.95f)
                lineToRelative(7.8f, 7.6f)
                curveToRelative(0.58f, 0.57f, 0.84f, 1.38f, 0.7f, 2.17f)
                lineToRelative(-1.84f, 10.74f)
                lineToRelative(9.64f, -5.07f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, 2.28f, 0f)
                lineToRelative(9.64f, 5.07f)
                lineToRelative(-1.84f, -10.74f)
                curveToRelative(-0.14f, -0.8f, 0.12f, -1.6f, 0.7f, -2.17f)
                lineToRelative(7.8f, -7.6f)
                lineToRelative(-10.78f, -1.56f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, -1.84f, -1.34f)
                lineTo(24f, 7.28f)
                close()
            }
        }.build()
        return _Star48!!
    }

@Suppress("ObjectPropertyName")
private var _Star48: ImageVector? = null
