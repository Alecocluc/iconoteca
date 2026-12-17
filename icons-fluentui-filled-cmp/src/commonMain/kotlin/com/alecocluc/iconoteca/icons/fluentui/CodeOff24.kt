package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeOff24: ImageVector
    get() {
        if (_CodeOff24 != null) {
            return _CodeOff24!!
        }
        _CodeOff24 = ImageVector.Builder(
            name = "CodeOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-8.27f, -8.27f)
                lineToRelative(-2.53f, 5.89f)
                arcToRelative(1f, 1f, 0f, false, true, -1.87f, -0.68f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(2.84f, -6.64f)
                lineToRelative(-3.24f, -3.24f)
                lineTo(4.4f, 12f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 1.49f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(3.97f, -3.97f)
                lineToRelative(-4.04f, -4.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(14.07f, 5.07f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-2.92f, 2.9f)
                lineToRelative(-1.4f, -1.41f)
                lineToRelative(2.2f, -2.2f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
                moveToRelative(-2.2f, -2.68f)
                arcToRelative(1f, 1f, 0f, false, true, 1.87f, 0.67f)
                lineToRelative(-0.04f, 0.11f)
                lineToRelative(-2.2f, 5.15f)
                lineTo(12.19f, 9f)
                lineToRelative(1.9f, -4.4f)
                close()
            }
        }.build()
        return _CodeOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CodeOff24: ImageVector? = null
