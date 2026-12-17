package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatCheckmark28: ImageVector
    get() {
        if (_ChatCheckmark28 != null) {
            return _ChatCheckmark28!!
        }
        _ChatCheckmark28 = ImageVector.Builder(
            name = "ChatCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, true, -5.64f, 22.6f)
                lineTo(3.6f, 25.95f)
                curveToRelative(-0.94f, 0.27f, -1.8f, -0.6f, -1.54f, -1.54f)
                lineToRelative(1.35f, -4.77f)
                arcTo(12f, 12f, 0f, false, true, 14f, 2f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, -9.14f, 15.68f)
                curveToRelative(0.1f, 0.17f, 0.13f, 0.38f, 0.07f, 0.57f)
                lineTo(3.61f, 24.4f)
                lineToRelative(4.64f, -1.32f)
                curveToRelative(0.2f, -0.06f, 0.4f, -0.03f, 0.57f, 0.07f)
                arcTo(10.5f, 10.5f, 0f, true, false, 14f, 3.5f)
                close()
                moveToRelative(4.47f, 6.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-6.5f, 6.5f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(2.97f, 2.97f)
                lineToRelative(5.97f, -5.97f)
                close()
            }
        }.build()
        return _ChatCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCheckmark28: ImageVector? = null
