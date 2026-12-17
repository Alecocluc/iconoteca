package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cookies16: ImageVector
    get() {
        if (_Cookies16 != null) {
            return _Cookies16!!
        }
        _Cookies16 = ImageVector.Builder(
            name = "Cookies16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 6.93f, 5.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.79f, -0.34f)
                arcToRelative(2f, 2f, 0f, false, true, -3.11f, -1.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.4f)
                arcToRelative(2f, 2f, 0f, false, true, -1.27f, -3.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.34f, -0.79f)
                arcTo(7.05f, 7.05f, 0f, false, false, 8f, 1f)
                close()
                moveToRelative(0f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(4.75f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(5.75f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _Cookies16!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies16: ImageVector? = null
