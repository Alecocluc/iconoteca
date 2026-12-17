package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Settings32: ImageVector
    get() {
        if (_Settings32 != null) {
            return _Settings32!!
        }
        _Settings32 = ImageVector.Builder(
            name = "Settings32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF70777D), 1f to Color(0xFFB9C0C7), start = Offset(22.72f, 28.93f), end = Offset(7.06f, 4.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(28.83f, 18.47f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, 0.54f, 1.63f)
                arcToRelative(14.27f, 14.27f, 0f, false, true, -3.16f, 5.45f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, -1.67f, 0.35f)
                lineToRelative(-1.95f, -0.86f)
                arcToRelative(1.47f, 1.47f, 0f, false, false, -2.07f, 1.2f)
                lineToRelative(-0.24f, 2.12f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, -1.12f, 1.28f)
                curveToRelative(-2.08f, 0.5f, -4.24f, 0.5f, -6.32f, 0f)
                arcToRelative(1.47f, 1.47f, 0f, false, true, -1.13f, -1.27f)
                lineToRelative(-0.23f, -2.13f)
                arcToRelative(1.48f, 1.48f, 0f, false, false, -2.07f, -1.2f)
                lineToRelative(-1.95f, 0.87f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, -1.67f, -0.35f)
                arcToRelative(14.27f, 14.27f, 0f, false, true, -3.16f, -5.45f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, 0.54f, -1.63f)
                lineToRelative(1.72f, -1.27f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, 0f, -2.4f)
                lineToRelative(-1.72f, -1.28f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, -0.54f, -1.62f)
                arcTo(14.25f, 14.25f, 0f, false, true, 5.8f, 6.47f)
                arcTo(1.44f, 1.44f, 0f, false, true, 6.88f, 6f)
                curveToRelative(0.2f, 0f, 0.4f, 0.04f, 0.58f, 0.12f)
                lineToRelative(1.95f, 0.85f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.07f, -1.2f)
                lineToRelative(0.24f, -2.12f)
                arcToRelative(1.46f, 1.46f, 0f, false, true, 1.14f, -1.29f)
                curveToRelative(1.04f, -0.22f, 2.1f, -0.34f, 3.15f, -0.36f)
                curveToRelative(1.05f, 0.02f, 2.1f, 0.14f, 3.13f, 0.36f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, 1.14f, 1.29f)
                lineToRelative(0.24f, 2.12f)
                arcToRelative(1.48f, 1.48f, 0f, false, false, 2.07f, 1.2f)
                lineToRelative(1.94f, -0.86f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, 1.68f, 0.35f)
                arcToRelative(14.23f, 14.23f, 0f, false, true, 3.15f, 5.44f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, -0.53f, 1.63f)
                lineTo(27.1f, 14.8f)
                arcToRelative(1.48f, 1.48f, 0f, false, false, 0f, 2.4f)
                lineToRelative(1.72f, 1.27f)
                close()
                moveTo(16f, 20f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
            }
        }.build()
        return _Settings32!!
    }

@Suppress("ObjectPropertyName")
private var _Settings32: ImageVector? = null
