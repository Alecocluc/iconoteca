package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultiple24: ImageVector
    get() {
        if (_ChatMultiple24 != null) {
            return _ChatMultiple24!!
        }
        _ChatMultiple24 = ImageVector.Builder(
            name = "ChatMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.56f, 3f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -6.8f, 10.67f)
                lineToRelative(-0.72f, 2.84f)
                curveToRelative(-0.23f, 0.92f, 0.59f, 1.75f, 1.5f, 1.53f)
                lineToRelative(2.93f, -0.7f)
                arcTo(7.5f, 7.5f, 0f, true, false, 9.56f, 3f)
                close()
                moveToRelative(-6f, 7.5f)
                arcToRelative(6f, 6f, 0f, true, true, 3.33f, 5.37f)
                lineToRelative(-0.24f, -0.12f)
                lineToRelative(-0.27f, 0.07f)
                lineToRelative(-2.78f, 0.66f)
                lineToRelative(0.69f, -2.7f)
                lineToRelative(0.07f, -0.28f)
                lineToRelative(-0.13f, -0.25f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, -0.67f, -2.75f)
                close()
                moveToRelative(11f, 10.5f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, -5.1f, -2f)
                arcToRelative(8.28f, 8.28f, 0f, false, false, 2.18f, -0.26f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 5.6f, 0.13f)
                lineToRelative(0.24f, -0.12f)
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
        return _ChatMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiple24: ImageVector? = null
