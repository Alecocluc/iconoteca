package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Chat32: ImageVector
    get() {
        if (_Chat32 != null) {
            return _Chat32!!
        }
        _Chat32 = ImageVector.Builder(
            name = "Chat32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcTo(14f, 14f, 0f, false, false, 3.63f, 22.56f)
                lineTo(2.06f, 28.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.85f, 1.85f)
                lineToRelative(5.53f, -1.57f)
                arcTo(14f, 14f, 0f, true, false, 16f, 2f)
                close()
                moveToRelative(0f, 27f)
                curveToRelative(-2.12f, 0f, -4.23f, -0.52f, -6.09f, -1.51f)
                lineToRelative(-0.36f, -0.2f)
                lineTo(3.64f, 29f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, -0.15f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.64f)
                lineToRelative(1.68f, -5.91f)
                lineToRelative(-0.19f, -0.36f)
                arcTo(13.02f, 13.02f, 0f, false, true, 16f, 3f)
                arcToRelative(13.01f, 13.01f, 0f, false, true, 0f, 26f)
                close()
                moveToRelative(5.5f, -16f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(-4f, 6f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _Chat32!!
    }

@Suppress("ObjectPropertyName")
private var _Chat32: ImageVector? = null
