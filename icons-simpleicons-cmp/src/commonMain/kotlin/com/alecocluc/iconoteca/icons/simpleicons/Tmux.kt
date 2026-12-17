package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tmux: ImageVector
    get() {
        if (_Tmux != null) {
            return _Tmux!!
        }
        _Tmux = ImageVector.Builder(
            name = "Tmux",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 2.251f)
                verticalLineTo(10.5f)
                horizontalLineTo(12.45f)
                verticalLineTo(0f)
                horizontalLineToRelative(9.3f)
                arcTo(2.251f, 2.251f, 0f, false, true, 24f, 2.251f)
                close()
                moveTo(12.45f, 11.4f)
                horizontalLineTo(24f)
                verticalLineToRelative(10.5f)
                horizontalLineToRelative(-0.008f)
                arcTo(2.25f, 2.25f, 0f, false, true, 21.75f, 24f)
                horizontalLineTo(2.25f)
                arcToRelative(2.247f, 2.247f, 0f, false, true, -2.242f, -2.1f)
                horizontalLineTo(0f)
                verticalLineTo(2.251f)
                arcTo(2.251f, 2.251f, 0f, false, true, 2.25f, 0f)
                horizontalLineToRelative(9.3f)
                verticalLineToRelative(21.6f)
                horizontalLineToRelative(0.9f)
                verticalLineTo(11.4f)
                close()
                moveToRelative(11.242f, 10.5f)
                horizontalLineTo(0.308f)
                arcToRelative(1.948f, 1.948f, 0f, false, false, 1.942f, 1.8f)
                horizontalLineToRelative(19.5f)
                arcToRelative(1.95f, 1.95f, 0f, false, false, 1.942f, -1.8f)
                close()
            }
        }.build()
        return _Tmux!!
    }

@Suppress("ObjectPropertyName")
private var _Tmux: ImageVector? = null
