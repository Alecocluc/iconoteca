package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Settings16: ImageVector
    get() {
        if (_Settings16 != null) {
            return _Settings16!!
        }
        _Settings16 = ImageVector.Builder(
            name = "Settings16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF70777D), 1f to Color(0xFFB9C0C7), start = Offset(10.87f, 13.53f), end = Offset(4.17f, 3.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.27f, 6.15f)
                curveToRelative(0.26f, -0.8f, 0.69f, -1.54f, 1.26f, -2.17f)
                curveToRelative(0.1f, -0.1f, 0.25f, -0.14f, 0.38f, -0.1f)
                lineToRelative(1.36f, 0.49f)
                arcToRelative(0.71f, 0.71f, 0f, false, false, 0.94f, -0.54f)
                lineToRelative(0.26f, -1.41f)
                arcToRelative(0.35f, 0.35f, 0f, false, true, 0.27f, -0.29f)
                arcToRelative(6.07f, 6.07f, 0f, false, true, 2.52f, 0f)
                curveToRelative(0.14f, 0.03f, 0.25f, 0.14f, 0.27f, 0.28f)
                lineToRelative(0.26f, 1.42f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0.94f, 0.54f)
                lineToRelative(1.36f, -0.49f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, 0.38f, 0.1f)
                curveToRelative(0.57f, 0.63f, 1f, 1.37f, 1.26f, 2.17f)
                curveToRelative(0.05f, 0.14f, 0f, 0.29f, -0.1f, 0.38f)
                lineToRelative(-1.1f, 0.93f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0f, 1.08f)
                lineToRelative(1.1f, 0.93f)
                curveToRelative(0.1f, 0.1f, 0.15f, 0.24f, 0.1f, 0.38f)
                curveToRelative(-0.26f, 0.8f, -0.69f, 1.54f, -1.26f, 2.17f)
                curveToRelative(-0.1f, 0.1f, -0.25f, 0.14f, -0.38f, 0.1f)
                lineToRelative(-1.36f, -0.49f)
                arcToRelative(0.71f, 0.71f, 0f, false, false, -0.94f, 0.54f)
                lineToRelative(-0.26f, 1.41f)
                arcToRelative(0.35f, 0.35f, 0f, false, true, -0.27f, 0.29f)
                arcToRelative(6.07f, 6.07f, 0f, false, true, -2.52f, 0f)
                arcToRelative(0.35f, 0.35f, 0f, false, true, -0.27f, -0.29f)
                lineToRelative(-0.26f, -1.41f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.94f, -0.54f)
                lineToRelative(-1.36f, 0.49f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, -0.38f, -0.1f)
                curveToRelative(-0.57f, -0.63f, -1f, -1.37f, -1.26f, -2.17f)
                arcToRelative(0.35f, 0.35f, 0f, false, true, 0.1f, -0.38f)
                lineToRelative(1.1f, -0.93f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0f, -1.08f)
                lineToRelative(-1.1f, -0.93f)
                arcToRelative(0.35f, 0.35f, 0f, false, true, -0.1f, -0.38f)
                close()
                moveTo(6.25f, 8f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.5f, 0f)
                close()
            }
        }.build()
        return _Settings16!!
    }

@Suppress("ObjectPropertyName")
private var _Settings16: ImageVector? = null
