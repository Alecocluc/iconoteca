package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeOff20: ImageVector
    get() {
        if (_CodeOff20 != null) {
            return _CodeOff20!!
        }
        _CodeOff20 = ImageVector.Builder(
            name = "CodeOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 10.71f)
                lineToRelative(-2.56f, 5.84f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.6f)
                lineToRelative(2.8f, -6.38f)
                lineTo(6f, 6.7f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.16f, 0.5f)
                lineTo(3.7f, 10f)
                lineToRelative(2.14f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.18f, 0.9f)
                lineToRelative(-2.5f, -3.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.92f)
                lineToRelative(2.5f, -3.25f)
                curveToRelative(0.15f, -0.2f, 0.4f, -0.3f, 0.63f, -0.29f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(12.14f, 4f)
                curveToRelative(0.33f, -0.25f, 0.8f, -0.19f, 1.05f, 0.14f)
                lineToRelative(2.5f, 3.25f)
                curveToRelative(0.21f, 0.27f, 0.21f, 0.65f, 0f, 0.92f)
                lineToRelative(-2.29f, 2.97f)
                lineToRelative(-1.07f, -1.07f)
                lineTo(16.3f, 10f)
                lineToRelative(-2.14f, -2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.13f, -1.04f)
                close()
                moveToRelative(-2.73f, -2.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.38f, 0.6f)
                lineToRelative(-2.07f, 4.7f)
                lineTo(9.73f, 7.6f)
                lineToRelative(1.83f, -4.16f)
                close()
            }
        }.build()
        return _CodeOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CodeOff20: ImageVector? = null
