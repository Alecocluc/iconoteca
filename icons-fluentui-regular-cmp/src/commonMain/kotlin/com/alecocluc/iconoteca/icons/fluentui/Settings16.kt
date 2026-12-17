package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Settings16: ImageVector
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
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(7f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(3.62f, -3.6f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.83f, -0.57f)
                lineToRelative(-0.26f, -1.42f)
                arcToRelative(0.35f, 0.35f, 0f, false, false, -0.27f, -0.28f)
                arcToRelative(6.07f, 6.07f, 0f, false, false, -2.52f, 0f)
                arcToRelative(0.35f, 0.35f, 0f, false, false, -0.27f, 0.29f)
                lineTo(6.2f, 3.83f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, -0.94f, 0.54f)
                lineToRelative(-1.36f, -0.49f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, -0.38f, 0.1f)
                curveToRelative(-0.57f, 0.63f, -1f, 1.37f, -1.26f, 2.17f)
                curveToRelative(-0.05f, 0.14f, 0f, 0.29f, 0.1f, 0.38f)
                lineToRelative(1.1f, 0.93f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0f, 1.08f)
                lineToRelative(-1.1f, 0.93f)
                curveToRelative(-0.1f, 0.1f, -0.15f, 0.24f, -0.1f, 0.38f)
                curveToRelative(0.26f, 0.8f, 0.69f, 1.54f, 1.26f, 2.17f)
                curveToRelative(0.1f, 0.1f, 0.25f, 0.14f, 0.38f, 0.1f)
                lineToRelative(1.36f, -0.49f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.94f, 0.54f)
                lineToRelative(0.26f, 1.41f)
                curveToRelative(0.02f, 0.15f, 0.13f, 0.26f, 0.27f, 0.29f)
                arcToRelative(6.07f, 6.07f, 0f, false, false, 2.52f, 0f)
                arcToRelative(0.35f, 0.35f, 0f, false, false, 0.27f, -0.29f)
                lineToRelative(0.26f, -1.41f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 0.94f, -0.54f)
                lineToRelative(1.36f, 0.49f)
                curveToRelative(0.13f, 0.04f, 0.28f, 0f, 0.38f, -0.1f)
                curveToRelative(0.57f, -0.63f, 1f, -1.37f, 1.26f, -2.17f)
                arcToRelative(0.35f, 0.35f, 0f, false, false, -0.1f, -0.38f)
                lineToRelative(-1.1f, -0.93f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0f, -1.08f)
                lineToRelative(1.1f, -0.93f)
                curveToRelative(0.1f, -0.1f, 0.15f, -0.24f, 0.1f, -0.38f)
                curveToRelative(-0.26f, -0.8f, -0.69f, -1.54f, -1.26f, -2.17f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, -0.38f, -0.1f)
                lineToRelative(-1.36f, 0.49f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, -0.11f, 0.03f)
                close()
                moveTo(4f, 4.98f)
                lineToRelative(0.94f, 0.33f)
                arcToRelative(1.71f, 1.71f, 0f, false, false, 2.25f, -1.3f)
                lineToRelative(0.18f, -0.97f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, 1.26f, 0f)
                lineToRelative(0.18f, 0.97f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, 2.25f, 1.3f)
                lineToRelative(0.94f, -0.33f)
                curveToRelative(0.26f, 0.33f, 0.47f, 0.7f, 0.63f, 1.08f)
                lineToRelative(-0.75f, 0.64f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, 0f, 2.6f)
                lineToRelative(0.75f, 0.64f)
                curveToRelative(-0.16f, 0.39f, -0.37f, 0.75f, -0.63f, 1.08f)
                lineToRelative(-0.94f, -0.33f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.25f, 1.3f)
                lineToRelative(-0.18f, 0.97f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, -1.26f, 0f)
                lineToRelative(-0.18f, -0.97f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.25f, -1.3f)
                lineToRelative(-0.94f, 0.33f)
                curveToRelative(-0.26f, -0.33f, -0.47f, -0.7f, -0.63f, -1.08f)
                lineToRelative(0.75f, -0.64f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, 0f, -2.6f)
                lineToRelative(-0.75f, -0.64f)
                curveToRelative(0.16f, -0.39f, 0.37f, -0.75f, 0.63f, -1.08f)
                close()
            }
        }.build()
        return _Settings16!!
    }

@Suppress("ObjectPropertyName")
private var _Settings16: ImageVector? = null
