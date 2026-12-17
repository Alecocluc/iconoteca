package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cookies28: ImageVector
    get() {
        if (_Cookies28 != null) {
            return _Cookies28!!
        }
        _Cookies28 = ImageVector.Builder(
            name = "Cookies28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 11.93f, 10.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.3f, -0.42f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, -6.13f, -2.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.53f, -0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.4f, -5.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.38f, -1.28f)
                curveTo(15.48f, 2.07f, 14.75f, 2f, 14f, 2f)
                close()
                moveToRelative(0f, 13.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveTo(10.25f, 19f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(8f, 12.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveTo(18.25f, 20f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
            }
        }.build()
        return _Cookies28!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies28: ImageVector? = null
