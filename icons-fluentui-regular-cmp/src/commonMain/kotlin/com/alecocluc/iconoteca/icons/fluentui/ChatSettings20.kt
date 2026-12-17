package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatSettings20: ImageVector
    get() {
        if (_ChatSettings20 != null) {
            return _ChatSettings20!!
        }
        _ChatSettings20 = ImageVector.Builder(
            name = "ChatSettings20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, false, false, -6.1f, 10.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, 0.37f)
                lineToRelative(-0.75f, 3.02f)
                lineToRelative(3.02f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.37f, 0.05f)
                curveToRelative(0.9f, 0.5f, 1.92f, 0.82f, 3.01f, 0.88f)
                curveToRelative(0.19f, 0.36f, 0.4f, 0.7f, 0.66f, 1f)
                arcToRelative(7.93f, 7.93f, 0f, false, true, -3.99f, -0.92f)
                lineTo(2.62f, 18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.61f)
                lineToRelative(0.9f, -3.64f)
                arcTo(8f, 8f, 0f, true, true, 18f, 10.26f)
                curveToRelative(-0.3f, -0.26f, -0.64f, -0.48f, -1f, -0.67f)
                arcTo(7f, 7f, 0f, false, false, 10f, 3f)
                close()
                moveToRelative(2.07f, 8.44f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, 2.48f)
                lineToRelative(-0.46f, 0.12f)
                arcToRelative(4.74f, 4.74f, 0f, false, false, 0.01f, 1.01f)
                lineToRelative(0.35f, 0.09f)
                arcTo(2f, 2f, 0f, false, true, 12f, 17.66f)
                lineToRelative(-0.13f, 0.42f)
                curveToRelative(0.26f, 0.2f, 0.54f, 0.38f, 0.84f, 0.52f)
                lineToRelative(0.32f, -0.35f)
                arcToRelative(2f, 2f, 0f, false, true, 2.91f, 0f)
                lineToRelative(0.34f, 0.36f)
                curveToRelative(0.3f, -0.13f, 0.57f, -0.3f, 0.82f, -0.5f)
                lineToRelative(-0.15f, -0.55f)
                arcToRelative(2f, 2f, 0f, false, true, 1.43f, -2.48f)
                lineToRelative(0.46f, -0.12f)
                arcToRelative(4.73f, 4.73f, 0f, false, false, -0.01f, -1.01f)
                lineToRelative(-0.35f, -0.09f)
                arcTo(2f, 2f, 0f, false, true, 17f, 11.34f)
                lineToRelative(0.13f, -0.42f)
                curveToRelative(-0.26f, -0.2f, -0.54f, -0.38f, -0.84f, -0.52f)
                lineToRelative(-0.32f, 0.35f)
                arcToRelative(2f, 2f, 0f, false, true, -2.91f, 0f)
                lineToRelative(-0.34f, -0.36f)
                curveToRelative(-0.3f, 0.13f, -0.57f, 0.3f, -0.82f, 0.5f)
                lineToRelative(0.16f, 0.55f)
                close()
                moveToRelative(2.43f, 4.06f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _ChatSettings20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatSettings20: ImageVector? = null
