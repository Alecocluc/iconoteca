package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Settings32: ImageVector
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
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 16f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                close()
                moveTo(5.9f, 6.3f)
                arcTo(0.96f, 0.96f, 0f, false, true, 7f, 6.11f)
                lineToRelative(1.8f, 0.83f)
                arcTo(2f, 2f, 0f, false, false, 11.6f, 5.4f)
                lineToRelative(0.3f, -2.18f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, 0.71f, -0.81f)
                arcToRelative(14.03f, 14.03f, 0f, false, true, 6.76f, 0f)
                curveToRelative(0.38f, 0.1f, 0.65f, 0.42f, 0.7f, 0.8f)
                lineToRelative(0.3f, 2.19f)
                arcToRelative(2f, 2f, 0f, false, false, 2.82f, 1.54f)
                lineToRelative(1.8f, -0.83f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, 1.1f, 0.2f)
                arcToRelative(13.99f, 13.99f, 0f, false, true, 3.35f, 5.79f)
                curveToRelative(0.11f, 0.4f, -0.05f, 0.8f, -0.38f, 1.04f)
                lineToRelative(-1.74f, 1.22f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 3.28f)
                lineToRelative(1.74f, 1.22f)
                curveToRelative(0.33f, 0.23f, 0.5f, 0.65f, 0.38f, 1.04f)
                curveToRelative(-0.64f, 2.2f, -1.8f, 4.19f, -3.35f, 5.8f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -1.1f, 0.19f)
                lineToRelative(-1.8f, -0.83f)
                arcToRelative(2f, 2f, 0f, false, false, -2.82f, 1.54f)
                lineToRelative(-0.3f, 2.18f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.7f, 0.81f)
                arcToRelative(14.03f, 14.03f, 0f, false, true, -6.76f, 0f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.7f, -0.8f)
                lineToRelative(-0.3f, -2.19f)
                arcToRelative(2f, 2f, 0f, false, false, -2.82f, -1.54f)
                lineToRelative(-1.8f, 0.83f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -1.1f, -0.2f)
                arcToRelative(13.99f, 13.99f, 0f, false, true, -3.35f, -5.79f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, 0.38f, -1.04f)
                lineToRelative(1.74f, -1.22f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -3.28f)
                lineToRelative(-1.74f, -1.22f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.38f, -1.04f)
                curveToRelative(0.64f, -2.2f, 1.8f, -4.19f, 3.35f, -5.8f)
                close()
                moveToRelative(-2.38f, 6.04f)
                lineToRelative(1.72f, 1.2f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 4.92f)
                lineToRelative(-1.72f, 1.2f)
                curveToRelative(0.6f, 2.02f, 1.66f, 3.83f, 3.07f, 5.31f)
                lineToRelative(1.79f, -0.82f)
                arcToRelative(3f, 3f, 0f, false, true, 4.23f, 2.32f)
                lineToRelative(0.29f, 2.16f)
                arcToRelative(13.03f, 13.03f, 0f, false, false, 6.2f, 0f)
                lineToRelative(0.3f, -2.16f)
                arcToRelative(3f, 3f, 0f, false, true, 4.22f, -2.32f)
                lineToRelative(1.79f, 0.82f)
                arcToRelative(12.99f, 12.99f, 0f, false, false, 3.07f, -5.3f)
                lineToRelative(-1.72f, -1.21f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -4.92f)
                lineToRelative(1.72f, -1.2f)
                arcToRelative(12.99f, 12.99f, 0f, false, false, -3.07f, -5.31f)
                lineToRelative(-1.79f, 0.82f)
                arcToRelative(3f, 3f, 0f, false, true, -4.23f, -2.32f)
                lineToRelative(-0.3f, -2.16f)
                arcToRelative(13.03f, 13.03f, 0f, false, false, -6.19f, 0f)
                lineToRelative(-0.3f, 2.16f)
                arcToRelative(3f, 3f, 0f, false, true, -4.22f, 2.32f)
                lineToRelative(-1.79f, -0.82f)
                arcToRelative(12.99f, 12.99f, 0f, false, false, -3.07f, 5.3f)
                close()
            }
        }.build()
        return _Settings32!!
    }

@Suppress("ObjectPropertyName")
private var _Settings32: ImageVector? = null
