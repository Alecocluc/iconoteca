package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatMultipleCheckmark24: ImageVector
    get() {
        if (_ChatMultipleCheckmark24 != null) {
            return _ChatMultipleCheckmark24!!
        }
        _ChatMultipleCheckmark24 = ImageVector.Builder(
            name = "ChatMultipleCheckmark24",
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
                moveTo(13.06f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.12f, -1f)
                lineToRelative(-3.5f, 3.94f)
                lineTo(7f, 10.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 1.1f)
                lineToRelative(2f, 1.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -0.06f)
                lineToRelative(4f, -4.5f)
                close()
                moveToRelative(1.5f, 12f)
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
        return _ChatMultipleCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultipleCheckmark24: ImageVector? = null
