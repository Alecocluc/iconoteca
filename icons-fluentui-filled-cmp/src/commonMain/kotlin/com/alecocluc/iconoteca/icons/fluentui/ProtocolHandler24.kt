package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProtocolHandler24: ImageVector
    get() {
        if (_ProtocolHandler24 != null) {
            return _ProtocolHandler24!!
        }
        _ProtocolHandler24 = ImageVector.Builder(
            name = "ProtocolHandler24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.48f, 17.73f)
                lineToRelative(-0.77f, -0.77f)
                lineToRelative(2.48f, -2.49f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -4.95f)
                lineTo(12.7f, 7.04f)
                lineToRelative(0.77f, -0.77f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(3.96f, 3.96f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 3.54f)
                lineToRelative(-3.96f, 3.96f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.54f, 0f)
                close()
                moveToRelative(1f, -3.96f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -3.54f)
                lineToRelative(-3.96f, -3.96f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineToRelative(-3.96f, 3.96f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 3.54f)
                lineToRelative(3.96f, 3.96f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.54f, 0f)
                lineToRelative(3.96f, -3.96f)
                close()
            }
        }.build()
        return _ProtocolHandler24!!
    }

@Suppress("ObjectPropertyName")
private var _ProtocolHandler24: ImageVector? = null
