package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceOof16: ImageVector
    get() {
        if (_PresenceOof16 != null) {
            return _PresenceOof16!!
        }
        _PresenceOof16 = ImageVector.Builder(
            name = "PresenceOof16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.2f, 6.2f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, -1.4f)
                lineTo(4.3f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineTo(7.42f, 9f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7.41f)
                lineToRelative(0.8f, -0.8f)
                close()
                moveTo(8f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcTo(8f, 8f, 0f, false, false, 8f, 0f)
                close()
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
            }
        }.build()
        return _PresenceOof16!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceOof16: ImageVector? = null
