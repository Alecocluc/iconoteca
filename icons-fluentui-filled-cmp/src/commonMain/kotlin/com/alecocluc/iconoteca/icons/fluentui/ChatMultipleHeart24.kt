package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatMultipleHeart24: ImageVector
    get() {
        if (_ChatMultipleHeart24 != null) {
            return _ChatMultipleHeart24!!
        }
        _ChatMultipleHeart24 = ImageVector.Builder(
            name = "ChatMultipleHeart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 4.41f, 6.84f)
                curveToRelative(-1.26f, 0.29f, -2.61f, 0.54f, -3.24f, 0.65f)
                arcToRelative(1f, 1f, 0f, false, true, -1.15f, -1.17f)
                curveToRelative(0.12f, -0.61f, 0.38f, -1.92f, 0.68f, -3.15f)
                arcTo(7.47f, 7.47f, 0f, false, true, 2f, 10.5f)
                close()
                moveToRelative(4.34f, -2.16f)
                curveToRelative(-0.79f, 0.8f, -0.79f, 2.08f, 0f, 2.87f)
                lineToRelative(2.95f, 2.95f)
                curveToRelative(0.12f, 0.12f, 0.32f, 0.12f, 0.44f, 0f)
                lineToRelative(2.93f, -2.93f)
                arcToRelative(2.03f, 2.03f, 0f, false, false, -2.88f, -2.88f)
                lineToRelative(-0.28f, 0.28f)
                lineToRelative(-0.29f, -0.28f)
                curveToRelative(-0.8f, -0.8f, -2.08f, -0.8f, -2.87f, 0f)
                close()
                moveTo(14.56f, 21f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, -5.1f, -2f)
                arcToRelative(8.28f, 8.28f, 0f, false, false, 2.18f, -0.26f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 5.6f, 0.14f)
                lineToRelative(0.24f, -0.13f)
                lineToRelative(0.26f, 0.07f)
                curveToRelative(0.92f, 0.22f, 1.96f, 0.44f, 2.74f, 0.6f)
                curveToRelative(-0.18f, -0.74f, -0.41f, -1.75f, -0.64f, -2.64f)
                lineToRelative(-0.07f, -0.28f)
                lineToRelative(0.13f, -0.25f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, -2.09f, -7.8f)
                arcToRelative(8.44f, 8.44f, 0f, false, false, -0.8f, -2.04f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 4.35f, 10.26f)
                lineToRelative(0.67f, 2.8f)
                curveToRelative(0.2f, 0.9f, -0.57f, 1.7f, -1.47f, 1.5f)
                curveToRelative(-0.72f, -0.15f, -1.87f, -0.39f, -2.91f, -0.63f)
                curveToRelative(-0.94f, 0.42f, -1.99f, 0.66f, -3.09f, 0.66f)
                close()
            }
        }.build()
        return _ChatMultipleHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultipleHeart24: ImageVector? = null
