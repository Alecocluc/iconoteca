package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProtocolHandler16: ImageVector
    get() {
        if (_ProtocolHandler16 != null) {
            return _ProtocolHandler16!!
        }
        _ProtocolHandler16 = ImageVector.Builder(
            name = "ProtocolHandler16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.59f, 4.41f)
                lineTo(1.4f, 6.6f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.82f)
                lineTo(3.6f, 11.6f)
                arcToRelative(2f, 2f, 0f, false, false, 2.82f, 0f)
                lineTo(8.6f, 9.4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.82f)
                lineTo(6.4f, 4.4f)
                arcToRelative(2f, 2f, 0f, false, false, -2.82f, 0f)
                close()
                moveToRelative(6f, 7.18f)
                lineToRelative(-0.88f, -0.88f)
                lineToRelative(0.58f, -0.59f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -4.24f)
                lineToRelative(-0.58f, -0.59f)
                lineToRelative(0.88f, -0.88f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineTo(14.6f, 6.6f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.82f)
                lineTo(12.4f, 11.6f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                close()
            }
        }.build()
        return _ProtocolHandler16!!
    }

@Suppress("ObjectPropertyName")
private var _ProtocolHandler16: ImageVector? = null
