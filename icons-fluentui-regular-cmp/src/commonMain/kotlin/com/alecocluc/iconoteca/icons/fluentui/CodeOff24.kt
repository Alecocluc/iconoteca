package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodeOff24: ImageVector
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
                lineToRelative(-8.48f, -8.48f)
                lineToRelative(-2.8f, 6.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.41f, -0.52f)
                lineToRelative(0.04f, -0.1f)
                lineToRelative(3.03f, -6.78f)
                lineToRelative(-3.73f, -3.73f)
                lineTo(3.81f, 12f)
                lineToRelative(3.72f, 3.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-4.25f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(4.1f, -4.1f)
                lineToRelative(-4.1f, -4.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(14.25f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(4.25f, 4.25f)
                curveToRelative(0.27f, 0.26f, 0.29f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-3.03f, 3.03f)
                lineToRelative(-1.07f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                lineToRelative(-3.71f, -3.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(-1.9f, -2.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.4f, 0.52f)
                lineToRelative(-0.04f, 0.1f)
                lineToRelative(-2.38f, 5.31f)
                lineToRelative(-1.13f, -1.14f)
                lineToRelative(2.15f, -4.79f)
                close()
            }
        }.build()
        return _CodeOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CodeOff24: ImageVector? = null
