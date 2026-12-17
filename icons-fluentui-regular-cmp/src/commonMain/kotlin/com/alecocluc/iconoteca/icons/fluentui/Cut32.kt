package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cut32: ImageVector
    get() {
        if (_Cut32 != null) {
            return _Cut32!!
        }
        _Cut32 = ImageVector.Builder(
            name = "Cut32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.45f, 2.16f)
                arcToRelative(1f, 1f, 0f, false, true, 1.33f, 0.21f)
                lineToRelative(0.06f, 0.08f)
                lineToRelative(11.05f, 16.97f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 7.61f, 5.08f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -9.29f, -3.99f)
                lineTo(16f, 15.58f)
                lineToRelative(-3.21f, 4.93f)
                arcTo(5.49f, 5.49f, 0f, false, true, 9f, 30f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 2.11f, -10.58f)
                lineToRelative(3.7f, -5.67f)
                lineToRelative(-6.65f, -10.2f)
                lineToRelative(-0.05f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.34f, -1.29f)
                close()
                moveTo(9f, 21f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 2.09f, 0.69f)
                lineToRelative(-0.18f, -0.12f)
                arcTo(3.48f, 3.48f, 0f, false, false, 9f, 21f)
                close()
                moveToRelative(14f, 0f)
                curveToRelative(-0.7f, 0f, -1.36f, 0.2f, -1.9f, 0.57f)
                lineToRelative(-0.19f, 0.12f)
                arcTo(3.5f, 3.5f, 0f, true, false, 23f, 21f)
                close()
                moveToRelative(-0.78f, -18.63f)
                arcToRelative(1f, 1f, 0f, false, true, 1.67f, 1.09f)
                lineToRelative(-0.05f, 0.09f)
                lineToRelative(-5.75f, 8.83f)
                lineToRelative(-1.2f, -1.84f)
                lineToRelative(5.27f, -8.09f)
                lineToRelative(0.06f, -0.08f)
                close()
            }
        }.build()
        return _Cut32!!
    }

@Suppress("ObjectPropertyName")
private var _Cut32: ImageVector? = null
