package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatHistory28: ImageVector
    get() {
        if (_ChatHistory28 != null) {
            return _ChatHistory28!!
        }
        _ChatHistory28 = ImageVector.Builder(
            name = "ChatHistory28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 5.53f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 3.07f, 15.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.57f, -0.07f)
                lineTo(3.6f, 24.39f)
                lineToRelative(1.32f, -4.64f)
                curveToRelative(0.06f, -0.19f, 0.03f, -0.4f, -0.07f, -0.57f)
                arcToRelative(10.45f, 10.45f, 0f, false, true, -1.18f, -7.13f)
                lineToRelative(0.14f, -0.52f)
                curveToRelative(0.2f, -0.66f, 0.38f, -1.3f, -0.32f, -1.5f)
                curveToRelative(-0.72f, -0.21f, -1.08f, 0.66f, -1.33f, 1.97f)
                arcToRelative(12.08f, 12.08f, 0f, false, false, 1.24f, 7.64f)
                lineToRelative(-1.36f, 4.77f)
                curveToRelative(-0.27f, 0.94f, 0.6f, 1.81f, 1.54f, 1.54f)
                lineToRelative(4.77f, -1.35f)
                arcTo(12f, 12f, 0f, true, false, 5.5f, 5.53f)
                close()
                moveTo(13.25f, 9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ChatHistory28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatHistory28: ImageVector? = null
