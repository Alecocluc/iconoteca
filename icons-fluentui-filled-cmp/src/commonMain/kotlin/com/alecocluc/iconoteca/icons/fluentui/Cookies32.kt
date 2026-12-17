package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cookies32: ImageVector
    get() {
        if (_Cookies32 != null) {
            return _Cookies32!!
        }
        _Cookies32 = ImageVector.Builder(
            name = "Cookies32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 13.9f, 12.32f)
                arcToRelative(1f, 1f, 0f, false, false, -1.75f, -0.53f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, -6.13f, -2.7f)
                arcToRelative(1f, 1f, 0f, false, false, -0.89f, -1.1f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.03f, -6.04f)
                arcToRelative(1f, 1f, 0f, false, false, -0.5f, -1.7f)
                curveTo(17.76f, 2.07f, 16.89f, 2f, 16f, 2f)
                close()
                moveToRelative(0f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(12.5f, 21f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(9f, 13.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(21.5f, 23f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _Cookies32!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies32: ImageVector? = null
