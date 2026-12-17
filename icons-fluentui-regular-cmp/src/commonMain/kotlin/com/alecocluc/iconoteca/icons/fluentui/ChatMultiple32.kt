package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultiple32: ImageVector
    get() {
        if (_ChatMultiple32 != null) {
            return _ChatMultiple32!!
        }
        _ChatMultiple32 = ImageVector.Builder(
            name = "ChatMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 13.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 5.8f, 9.4f)
                lineTo(3.9f, 23.93f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.84f, -1.83f)
                lineToRelative(1.05f, -3.92f)
                arcTo(10.43f, 10.43f, 0f, false, true, 2f, 13.5f)
                close()
                moveToRelative(2f, 0f)
                curveToRelative(0f, 1.48f, 0.38f, 2.88f, 1.05f, 4.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0.09f, 0.74f)
                lineToRelative(-0.93f, 3.46f)
                lineToRelative(3.45f, -0.93f)
                arcToRelative(1f, 1f, 0f, false, true, 0.75f, 0.1f)
                arcTo(8.5f, 8.5f, 0f, true, false, 4f, 13.5f)
                close()
                moveToRelative(8.5f, 12f)
                curveToRelative(0.67f, 0f, 1.32f, -0.05f, 1.95f, -0.16f)
                arcToRelative(8.46f, 8.46f, 0f, false, false, 9.14f, 0.61f)
                arcToRelative(1f, 1f, 0f, false, true, 0.75f, -0.09f)
                lineToRelative(3.45f, 0.93f)
                lineToRelative(-0.93f, -3.46f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, -0.74f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -2.62f, -11.08f)
                curveToRelative(-0.16f, -0.94f, -0.43f, -1.85f, -0.8f, -2.7f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 5.36f, 14.38f)
                lineToRelative(1.05f, 3.92f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.84f, 1.83f)
                lineTo(24.2f, 27.9f)
                arcToRelative(10.46f, 10.46f, 0f, false, true, -12.55f, -2.42f)
                curveToRelative(0.28f, 0.02f, 0.56f, 0.03f, 0.85f, 0.03f)
                close()
            }
        }.build()
        return _ChatMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiple32: ImageVector? = null
