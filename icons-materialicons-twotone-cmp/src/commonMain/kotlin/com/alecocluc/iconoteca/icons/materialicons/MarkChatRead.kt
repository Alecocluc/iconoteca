package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MarkChatRead: ImageVector
    get() {
        if (_MarkChatRead != null) {
            return _MarkChatRead!!
        }
        _MarkChatRead = ImageVector.Builder(
            name = "MarkChatRead",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 10f)
                curveToRelative(0.34f, 0f, 0.67f, 0.03f, 1f, 0.08f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(8.08f)
                curveToRelative(0.49f, -3.39f, 3.39f, -6f, 6.92f, -6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.34f, 20f)
                lineToRelative(-3.54f, -3.54f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(4.24f, -4.24f)
                lineTo(23f, 14.34f)
                lineTo(17.34f, 20f)
                close()
                moveToRelative(-5.26f, -4f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(6.08f)
                curveToRelative(0.71f, 0.1f, 1.38f, 0.31f, 2f, 0.6f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, -0.14f, 0.02f, -0.27f, 0.03f, -0.4f)
                curveToRelative(-0.02f, -0.2f, -0.03f, -0.4f, -0.03f, -0.6f)
                curveToRelative(0f, -0.34f, 0.03f, -0.67f, 0.08f, -1f)
                close()
            }
        }.build()
        return _MarkChatRead!!
    }

@Suppress("ObjectPropertyName")
private var _MarkChatRead: ImageVector? = null
