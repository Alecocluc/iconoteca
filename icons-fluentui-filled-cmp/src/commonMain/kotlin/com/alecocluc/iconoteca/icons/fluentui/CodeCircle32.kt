package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeCircle32: ImageVector
    get() {
        if (_CodeCircle32 != null) {
            return _CodeCircle32!!
        }
        _CodeCircle32 = ImageVector.Builder(
            name = "CodeCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30f, 16f)
                arcToRelative(14f, 14f, 0f, true, false, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 28f, 0f)
                close()
                moveTo(19.92f, 9.4f)
                lineToRelative(-6f, 14f)
                arcToRelative(1f, 1f, 0f, true, true, -1.84f, -0.8f)
                lineToRelative(6f, -14f)
                arcToRelative(1f, 1f, 0f, false, true, 1.84f, 0.8f)
                close()
                moveToRelative(-8.26f, 3.85f)
                lineTo(8.52f, 16f)
                lineToRelative(3.14f, 2.75f)
                arcToRelative(1f, 1f, 0f, true, true, -1.32f, 1.5f)
                lineToRelative(-4f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.5f)
                lineToRelative(4f, -3.5f)
                arcToRelative(1f, 1f, 0f, true, true, 1.32f, 1.5f)
                close()
                moveToRelative(8.59f, 6.9f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, -1.4f)
                lineTo(23.47f, 16f)
                lineToRelative(-3.14f, -2.75f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -1.5f)
                lineToRelative(4f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.5f)
                lineToRelative(-4f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, -0.1f)
                close()
            }
        }.build()
        return _CodeCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _CodeCircle32: ImageVector? = null
