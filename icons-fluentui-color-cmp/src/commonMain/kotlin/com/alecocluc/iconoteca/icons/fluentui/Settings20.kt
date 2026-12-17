package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Settings20: ImageVector
    get() {
        if (_Settings20 != null) {
            return _Settings20!!
        }
        _Settings20 = ImageVector.Builder(
            name = "Settings20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF70777D), 1f to Color(0xFFB9C0C7), start = Offset(14.06f, 17.84f), end = Offset(4.53f, 3.07f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1.91f, 7.38f)
                arcTo(8.5f, 8.5f, 0f, false, true, 3.7f, 4.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.13f)
                lineToRelative(1.92f, 0.68f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, -0.76f)
                lineToRelative(0.36f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, -0.4f)
                arcToRelative(8.53f, 8.53f, 0f, false, true, 3.55f, 0f)
                curveToRelative(0.2f, 0.04f, 0.35f, 0.2f, 0.38f, 0.4f)
                lineToRelative(0.37f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, 0.76f)
                lineToRelative(1.92f, -0.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, 0.13f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 1.78f, 3.08f)
                curveToRelative(0.06f, 0.2f, 0f, 0.4f, -0.15f, 0.54f)
                lineToRelative(-1.56f, 1.32f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.52f)
                lineToRelative(1.56f, 1.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -1.78f, 3.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.54f, 0.13f)
                lineToRelative(-1.92f, -0.68f)
                arcToRelative(1f, 1f, 0f, false, false, -1.32f, 0.76f)
                lineToRelative(-0.37f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, 0.4f)
                arcToRelative(8.53f, 8.53f, 0f, false, true, -3.56f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.39f, -0.4f)
                lineToRelative(-0.36f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.32f, -0.76f)
                lineToRelative(-1.92f, 0.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.54f, -0.13f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -1.78f, -3.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.54f)
                lineToRelative(1.56f, -1.32f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.52f)
                lineTo(2.06f, 7.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, -0.54f)
                close()
                moveTo(8f, 10f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
            }
        }.build()
        return _Settings20!!
    }

@Suppress("ObjectPropertyName")
private var _Settings20: ImageVector? = null
