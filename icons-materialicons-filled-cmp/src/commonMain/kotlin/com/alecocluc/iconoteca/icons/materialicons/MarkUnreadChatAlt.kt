package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.MarkUnreadChatAlt: ImageVector
    get() {
        if (_MarkUnreadChatAlt != null) {
            return _MarkUnreadChatAlt!!
        }
        _MarkUnreadChatAlt = ImageVector.Builder(
            name = "MarkUnreadChatAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 3f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8f)
                verticalLineTo(6f)
                horizontalLineToRelative(9.03f)
                arcToRelative(4.906f, 4.906f, 0f, false, true, -0.92f, -4f)
                horizontalLineTo(4.01f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                lineTo(2f, 22f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6.97f)
                curveTo(21.16f, 7.61f, 20.13f, 8f, 19f, 8f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8f, 6f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(4f, -3f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _MarkUnreadChatAlt!!
    }

@Suppress("ObjectPropertyName")
private var _MarkUnreadChatAlt: ImageVector? = null
