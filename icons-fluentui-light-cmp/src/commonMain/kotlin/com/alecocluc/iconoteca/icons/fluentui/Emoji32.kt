package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Emoji32: ImageVector
    get() {
        if (_Emoji32 != null) {
            return _Emoji32!!
        }
        _Emoji32 = ImageVector.Builder(
            name = "Emoji32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.92f, 19.73f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.84f, 0.54f)
                arcTo(8.26f, 8.26f, 0f, false, false, 16f, 24f)
                curveToRelative(2.84f, 0f, 5.5f, -1.48f, 6.92f, -3.73f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.84f, -0.54f)
                arcTo(7.26f, 7.26f, 0f, false, true, 16f, 23f)
                arcToRelative(7.26f, 7.26f, 0f, false, true, -6.08f, -3.27f)
                close()
                moveTo(13.5f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(6.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveTo(3f, 16f)
                arcToRelative(13f, 13f, 0f, true, true, 26f, 0f)
                arcToRelative(13f, 13f, 0f, false, true, -26f, 0f)
                close()
            }
        }.build()
        return _Emoji32!!
    }

@Suppress("ObjectPropertyName")
private var _Emoji32: ImageVector? = null
