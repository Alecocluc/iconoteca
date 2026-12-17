package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PresenceOof20: ImageVector
    get() {
        if (_PresenceOof20 != null) {
            return _PresenceOof20!!
        }
        _PresenceOof20 = ImageVector.Builder(
            name = "PresenceOof20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.7f, 7.7f)
                arcTo(1f, 1f, 0f, true, false, 9.28f, 6.3f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.41f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, -1.41f)
                lineToRelative(-1.3f, -1.3f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9.4f)
                lineToRelative(1.3f, -1.29f)
                close()
                moveTo(10f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
            }
        }.build()
        return _PresenceOof20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceOof20: ImageVector? = null
