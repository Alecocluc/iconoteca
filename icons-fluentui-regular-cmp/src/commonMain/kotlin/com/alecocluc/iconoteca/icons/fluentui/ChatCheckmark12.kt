package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatCheckmark12: ImageVector
    get() {
        if (_ChatCheckmark12 != null) {
            return _ChatCheckmark12!!
        }
        _ChatCheckmark12 = ImageVector.Builder(
            name = "ChatCheckmark12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(5f, 5f, 0f, true, true, -2.4f, 9.38f)
                lineToRelative(-1.95f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.6f, -1.95f)
                arcTo(5f, 5f, 0f, false, true, 6f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(4f, 4f, 0f, false, false, -3.42f, 6.08f)
                curveToRelative(0.08f, 0.12f, 0.1f, 0.27f, 0.05f, 0.4f)
                lineToRelative(-0.38f, 1.26f)
                lineToRelative(1.26f, -0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.05f)
                arcTo(4f, 4f, 0f, true, false, 6f, 2f)
                close()
                moveToRelative(1.65f, 2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(5.5f, 6.54f)
                lineTo(7.65f, 4.4f)
                close()
            }
        }.build()
        return _ChatCheckmark12!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCheckmark12: ImageVector? = null
