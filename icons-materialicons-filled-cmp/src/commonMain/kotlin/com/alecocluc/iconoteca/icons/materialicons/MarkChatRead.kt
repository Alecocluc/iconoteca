package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.MarkChatRead: ImageVector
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
            ) {
                moveToRelative(17.34f, 20f)
                lineToRelative(-3.54f, -3.54f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(4.24f, -4.24f)
                lineTo(23f, 14.34f)
                lineTo(17.34f, 20f)
                close()
                moveTo(12f, 17f)
                arcToRelative(6.995f, 6.995f, 0f, false, true, 10f, -6.32f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, -0.17f, 0.01f, -0.33f, 0.03f, -0.5f)
                arcTo(4.07f, 4.07f, 0f, false, true, 12f, 17f)
                close()
            }
        }.build()
        return _MarkChatRead!!
    }

@Suppress("ObjectPropertyName")
private var _MarkChatRead: ImageVector? = null
