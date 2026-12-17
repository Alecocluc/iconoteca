package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Emoji16: ImageVector
    get() {
        if (_Emoji16 != null) {
            return _Emoji16!!
        }
        _Emoji16 = ImageVector.Builder(
            name = "Emoji16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-0.11f, 1.92f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.75f, 0.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5.22f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.75f, -0.66f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.72f, 0f)
                close()
                moveTo(10.5f, 7f)
                arcTo(0.75f, 0.75f, 0f, true, true, 9f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(14f, 8f)
                arcTo(6f, 6f, 0f, true, false, 2f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
                moveTo(3f, 8f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcTo(5f, 5f, 0f, false, true, 3f, 8f)
                close()
            }
        }.build()
        return _Emoji16!!
    }

@Suppress("ObjectPropertyName")
private var _Emoji16: ImageVector? = null
