package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cookies20: ImageVector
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
                moveTo(6f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-6f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(3f, -12f)
                arcToRelative(8f, 8f, 0f, true, false, 7.87f, 6.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.87f, -0.24f)
                arcTo(2f, 2f, 0f, false, true, 13.5f, 7f)
                curveToRelative(0f, -0.26f, -0.18f, -0.5f, -0.44f, -0.55f)
                arcToRelative(2f, 2f, 0f, false, true, -0.95f, -3.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.24f, -0.85f)
                arcTo(8.02f, 8.02f, 0f, false, false, 10f, 2f)
                close()
                moveToRelative(-7f, 8f)
                arcToRelative(7f, 7f, 0f, false, true, 7.87f, -6.95f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 1.65f, 4.29f)
                arcToRelative(3f, 3f, 0f, false, false, 4.47f, 2.26f)
                lineToRelative(0.01f, 0.4f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                close()
            }
        }.build()
        return _Cookies20!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies20: ImageVector? = null
