package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Emoji20: ImageVector
    get() {
        if (_Emoji20 != null) {
            return _Emoji20!!
        }
        _Emoji20 = ImageVector.Builder(
            name = "Emoji20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
                moveToRelative(10.5f, -1.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-1.61f, 4.01f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.78f, 0.63f)
                arcToRelative(5f, 5f, 0f, false, false, 7.78f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.78f, -0.63f)
                arcToRelative(4f, 4f, 0f, false, true, -6.22f, 0f)
                close()
            }
        }.build()
        return _Emoji20!!
    }

@Suppress("ObjectPropertyName")
private var _Emoji20: ImageVector? = null
