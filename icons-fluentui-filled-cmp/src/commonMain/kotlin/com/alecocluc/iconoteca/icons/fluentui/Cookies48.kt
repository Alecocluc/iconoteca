package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cookies48: ImageVector
    get() {
        if (_Cookies48 != null) {
            return _Cookies48!!
        }
        _Cookies48 = ImageVector.Builder(
            name = "Cookies48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 19.73f, 16.71f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.25f, -0.52f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -9.96f, -2.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.93f, -1.11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -1.95f, -9.68f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.5f, -2.21f)
                arcTo(20.08f, 20.08f, 0f, false, false, 24f, 4f)
                close()
                moveToRelative(0f, 22f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(-6f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(-4f, -12f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(18f, 14f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _Cookies48!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies48: ImageVector? = null
