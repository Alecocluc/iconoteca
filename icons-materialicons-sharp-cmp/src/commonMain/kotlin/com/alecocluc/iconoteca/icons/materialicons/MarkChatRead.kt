package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.MarkChatRead: ImageVector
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
                moveTo(12.03f, 17.5f)
                curveToRelative(-0.02f, 0.17f, -0.03f, 0.33f, -0.03f, 0.5f)
                horizontalLineTo(6f)
                lineToRelative(-4f, 4f)
                verticalLineTo(2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(8.68f)
                arcTo(6.995f, 6.995f, 0f, false, false, 12f, 17f)
                curveToRelative(0f, 0.17f, 0.01f, 0.33f, 0.03f, 0.5f)
                close()
                moveTo(23f, 14.34f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-4.24f, 4.24f)
                lineToRelative(-2.12f, -2.12f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(17.34f, 20f)
                lineTo(23f, 14.34f)
                close()
            }
        }.build()
        return _MarkChatRead!!
    }

@Suppress("ObjectPropertyName")
private var _MarkChatRead: ImageVector? = null
