package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MarkChatUnread: ImageVector
    get() {
        if (_MarkChatUnread != null) {
            return _MarkChatUnread!!
        }
        _MarkChatUnread = ImageVector.Builder(
            name = "MarkChatUnread",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 16f)
                horizontalLineToRelative(16f)
                verticalLineTo(7.9f)
                arcTo(5f, 5f, 0f, false, true, 14.1f, 4f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 7.9f)
                curveToRelative(0.74f, -0.15f, 1.42f, -0.48f, 2f, -0.92f)
                verticalLineTo(16f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(6f)
                lineToRelative(-4f, 4f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10.1f)
                curveToRelative(-0.06f, 0.32f, -0.1f, 0.66f, -0.1f, 1f)
                reflectiveCurveToRelative(0.04f, 0.68f, 0.1f, 1f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineTo(7.9f)
                close()
                moveTo(16f, 3f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                close()
            }
        }.build()
        return _MarkChatUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkChatUnread: ImageVector? = null
