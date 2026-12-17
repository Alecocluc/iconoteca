package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Emoji24: ImageVector
    get() {
        if (_Emoji24 != null) {
            return _Emoji24!!
        }
        _Emoji24 = ImageVector.Builder(
            name = "Emoji24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveTo(8.46f, 14.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.18f, 0.93f)
                arcToRelative(6f, 6f, 0f, false, false, 9.43f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.18f, -0.92f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -7.07f, 0f)
                close()
                moveTo(9f, 8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _Emoji24!!
    }

@Suppress("ObjectPropertyName")
private var _Emoji24: ImageVector? = null
