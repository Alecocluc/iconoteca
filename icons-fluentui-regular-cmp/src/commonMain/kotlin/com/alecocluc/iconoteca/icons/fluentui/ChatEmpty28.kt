package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatEmpty28: ImageVector
    get() {
        if (_ChatEmpty28 != null) {
            return _ChatEmpty28!!
        }
        _ChatEmpty28 = ImageVector.Builder(
            name = "ChatEmpty28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, -9.14f, 15.68f)
                curveToRelative(0.1f, 0.17f, 0.13f, 0.38f, 0.07f, 0.57f)
                lineTo(3.61f, 24.4f)
                lineToRelative(4.64f, -1.32f)
                curveToRelative(0.2f, -0.06f, 0.4f, -0.03f, 0.57f, 0.07f)
                arcTo(10.5f, 10.5f, 0f, true, false, 14f, 3.5f)
                close()
                moveTo(2f, 14f)
                arcToRelative(12f, 12f, 0f, true, true, 6.36f, 10.6f)
                lineTo(3.6f, 25.95f)
                curveToRelative(-0.94f, 0.27f, -1.8f, -0.6f, -1.54f, -1.54f)
                lineToRelative(1.36f, -4.77f)
                curveTo(2.5f, 17.96f, 2f, 16.04f, 2f, 14f)
                close()
            }
        }.build()
        return _ChatEmpty28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatEmpty28: ImageVector? = null
