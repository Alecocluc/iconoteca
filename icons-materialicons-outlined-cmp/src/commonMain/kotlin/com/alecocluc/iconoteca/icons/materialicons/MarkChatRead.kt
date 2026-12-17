package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MarkChatRead: ImageVector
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
                moveTo(12f, 18f)
                horizontalLineTo(6f)
                lineToRelative(-4f, 4f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(11f, -3.66f)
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
