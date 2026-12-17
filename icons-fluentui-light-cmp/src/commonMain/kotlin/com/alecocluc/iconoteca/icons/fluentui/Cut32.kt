package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Cut32: ImageVector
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
                moveTo(8.22f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, 0.07f)
                lineToRelative(0.07f, 0.07f)
                lineTo(20.4f, 19.65f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -0.84f, 0.55f)
                lineTo(16f, 14.8f)
                lineToRelative(-3.57f, 5.41f)
                arcToRelative(5.49f, 5.49f, 0f, true, true, -0.84f, -0.55f)
                lineToRelative(3.81f, -5.77f)
                lineToRelative(-7.32f, -11.1f)
                lineToRelative(-0.04f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.18f, -0.6f)
                close()
                moveTo(9f, 20f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 2.7f, 0.9f)
                lineToRelative(-0.22f, -0.16f)
                arcTo(4.48f, 4.48f, 0f, false, false, 9f, 20f)
                close()
                moveToRelative(14f, 0f)
                curveToRelative(-0.92f, 0f, -1.77f, 0.27f, -2.48f, 0.74f)
                lineToRelative(-0.22f, 0.16f)
                arcTo(4.5f, 4.5f, 0f, true, false, 23f, 20f)
                close()
                moveToRelative(0.15f, -17.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.81f, 0.54f)
                lineToRelative(-0.04f, 0.09f)
                lineToRelative(-6.72f, 10.19f)
                lineToRelative(-0.6f, -0.9f)
                lineToRelative(6.48f, -9.85f)
                lineToRelative(0.07f, -0.07f)
                close()
            }
        }.build()
        return _Cut32!!
    }

@Suppress("ObjectPropertyName")
private var _Cut32: ImageVector? = null
