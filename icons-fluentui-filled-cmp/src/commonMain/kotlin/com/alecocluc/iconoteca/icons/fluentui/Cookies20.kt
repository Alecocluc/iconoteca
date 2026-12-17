package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cookies20: ImageVector
    get() {
        if (_Cookies20 != null) {
            return _Cookies20!!
        }
        _Cookies20 = ImageVector.Builder(
            name = "Cookies20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, false, true, 9.87f, -7.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.24f, 0.85f)
                arcToRelative(2f, 2f, 0f, false, false, 0.95f, 3.38f)
                curveToRelative(0.26f, 0.06f, 0.44f, 0.29f, 0.44f, 0.55f)
                arcTo(2f, 2f, 0f, false, false, 17f, 8.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.87f, 0.24f)
                arcTo(8f, 8f, 0f, true, true, 2f, 10f)
                close()
                moveToRelative(5f, -2f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-6f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Cookies20!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies20: ImageVector? = null
