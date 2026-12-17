package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProtocolHandler20: ImageVector
    get() {
        if (_ProtocolHandler20 != null) {
            return _ProtocolHandler20!!
        }
        _ProtocolHandler20 = ImageVector.Builder(
            name = "ProtocolHandler20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.59f, 5.41f)
                lineTo(2.4f, 8.6f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.82f)
                lineTo(5.6f, 14.6f)
                arcToRelative(2f, 2f, 0f, false, false, 2.82f, 0f)
                lineToRelative(3.18f, -3.18f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.82f)
                lineTo(8.4f, 5.4f)
                arcToRelative(2f, 2f, 0f, false, false, -2.82f, 0f)
                close()
                moveTo(3.12f, 9.3f)
                lineTo(6.3f, 6.12f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(3.17f, 3.17f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineTo(7.7f, 13.88f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineTo(3.12f, 10.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
                moveToRelative(8.47f, 5.3f)
                lineToRelative(-0.88f, -0.88f)
                lineToRelative(0.7f, -0.71f)
                lineToRelative(0.88f, 0.88f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(3.17f, -3.17f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineTo(13.7f, 6.12f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-0.88f, 0.88f)
                lineToRelative(-0.7f, -0.7f)
                lineToRelative(0.88f, -0.89f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineTo(17.6f, 8.6f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.82f)
                lineTo(14.4f, 14.6f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                close()
            }
        }.build()
        return _ProtocolHandler20!!
    }

@Suppress("ObjectPropertyName")
private var _ProtocolHandler20: ImageVector? = null
