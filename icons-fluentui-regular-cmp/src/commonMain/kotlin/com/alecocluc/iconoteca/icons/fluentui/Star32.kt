package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Star32: ImageVector
    get() {
        if (_Star32 != null) {
            return _Star32!!
        }
        _Star32 = ImageVector.Builder(
            name = "Star32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.26f, 12.34f)
                lineToRelative(6.17f, 0.9f)
                lineToRelative(-4.47f, 4.4f)
                arcToRelative(2f, 2f, 0f, false, false, -0.58f, 1.76f)
                lineToRelative(1.06f, 6.18f)
                lineToRelative(-5.5f, -2.91f)
                arcToRelative(2f, 2f, 0f, false, false, -1.87f, 0f)
                lineToRelative(-5.5f, 2.91f)
                lineToRelative(1.05f, -6.18f)
                arcToRelative(2f, 2f, 0f, false, false, -0.57f, -1.77f)
                lineToRelative(-4.48f, -4.39f)
                lineToRelative(6.18f, -0.9f)
                arcToRelative(2f, 2f, 0f, false, false, 1.5f, -1.1f)
                lineTo(16f, 5.64f)
                lineToRelative(2.75f, 5.6f)
                arcToRelative(2f, 2f, 0f, false, false, 1.5f, 1.1f)
                close()
                moveToRelative(-2.91f, -8.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-3.2f, 6.52f)
                lineToRelative(-7.17f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.83f, 2.55f)
                lineToRelative(5.2f, 5.1f)
                lineToRelative(-1.23f, 7.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.18f, 1.58f)
                lineToRelative(6.4f, -3.38f)
                lineToRelative(6.4f, 3.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.18f, -1.58f)
                lineToRelative(-1.22f, -7.18f)
                lineToRelative(5.2f, -5.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.84f, -2.55f)
                lineToRelative(-7.17f, -1.05f)
                lineToRelative(-3.2f, -6.52f)
                close()
            }
        }.build()
        return _Star32!!
    }

@Suppress("ObjectPropertyName")
private var _Star32: ImageVector? = null
