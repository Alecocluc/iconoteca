package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sparkle32: ImageVector
    get() {
        if (_Sparkle32 != null) {
            return _Sparkle32!!
        }
        _Sparkle32 = ImageVector.Builder(
            name = "Sparkle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 21f)
                arcToRelative(2.07f, 2.07f, 0f, false, true, -1.96f, -1.4f)
                lineToRelative(-0.8f, -2.42f)
                arcToRelative(3.8f, 3.8f, 0f, false, false, -2.43f, -2.44f)
                lineToRelative(-2.4f, -0.78f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, -0.03f, -3.93f)
                lineToRelative(2.44f, -0.79f)
                arcToRelative(3.85f, 3.85f, 0f, false, false, 2.36f, -2.38f)
                lineToRelative(0.8f, -2.46f)
                arcToRelative(2.07f, 2.07f, 0f, false, true, 3.17f, -1.03f)
                curveToRelative(0.35f, 0.25f, 0.62f, 0.6f, 0.76f, 1f)
                lineToRelative(0.8f, 2.44f)
                arcToRelative(3.83f, 3.83f, 0f, false, false, 2.42f, 2.43f)
                lineToRelative(2.4f, 0.78f)
                arcToRelative(2.07f, 2.07f, 0f, false, true, 0.08f, 3.94f)
                lineToRelative(-2.43f, 0.8f)
                arcToRelative(3.81f, 3.81f, 0f, false, false, -2.43f, 2.42f)
                lineToRelative(-0.78f, 2.4f)
                arcTo(2.06f, 2.06f, 0f, false, true, 12f, 21f)
                close()
                moveToRelative(11.5f, 9f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.64f, -1.16f)
                lineToRelative(-0.54f, -1.68f)
                arcToRelative(2.28f, 2.28f, 0f, false, false, -1.48f, -1.48f)
                lineToRelative(-1.65f, -0.53f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.03f, -3.3f)
                lineToRelative(1.69f, -0.54f)
                arcToRelative(2.32f, 2.32f, 0f, false, false, 1.43f, -1.47f)
                lineToRelative(0.54f, -1.65f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, 3.29f, -0.02f)
                lineToRelative(0.54f, 1.67f)
                arcToRelative(2.33f, 2.33f, 0f, false, false, 1.48f, 1.47f)
                lineToRelative(1.65f, 0.54f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, 0.05f, 3.3f)
                lineToRelative(-1.67f, 0.54f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -1.47f, 1.47f)
                lineToRelative(-0.54f, 1.65f)
                arcTo(1.76f, 1.76f, 0f, false, true, 23.5f, 30f)
                close()
            }
        }.build()
        return _Sparkle32!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkle32: ImageVector? = null
