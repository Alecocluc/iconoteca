package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleHintHalfVertical16: ImageVector
    get() {
        if (_CircleHintHalfVertical16 != null) {
            return _CircleHintHalfVertical16!!
        }
        _CircleHintHalfVertical16 = ImageVector.Builder(
            name = "CircleHintHalfVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                curveToRelative(0.45f, 0f, 0.89f, 0.04f, 1.31f, 0.12f)
                curveToRelative(0.44f, 0.09f, 0.66f, 0.56f, 0.5f, 0.97f)
                arcToRelative(0.84f, 0.84f, 0f, false, true, -0.93f, 0.48f)
                arcToRelative(5.51f, 5.51f, 0f, true, false, -0.02f, 10.86f)
                curveToRelative(0.4f, -0.06f, 0.8f, 0.14f, 0.94f, 0.53f)
                curveToRelative(0.14f, 0.4f, -0.09f, 0.84f, -0.5f, 0.92f)
                arcTo(7.02f, 7.02f, 0f, false, true, 1f, 8f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, -7f)
                close()
                moveToRelative(5.46f, 10.03f)
                curveToRelative(0.37f, 0.2f, 0.5f, 0.66f, 0.26f, 1f)
                arcToRelative(7.04f, 7.04f, 0f, false, true, -1.75f, 1.73f)
                curveToRelative(-0.38f, 0.27f, -0.9f, 0.06f, -1.05f, -0.38f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, 0.33f, -0.94f)
                curveToRelative(0.44f, -0.33f, 0.83f, -0.71f, 1.15f, -1.15f)
                curveToRelative(0.25f, -0.32f, 0.7f, -0.46f, 1.06f, -0.26f)
                close()
                moveToRelative(0.52f, -4.74f)
                curveToRelative(0.4f, -0.13f, 0.84f, 0.1f, 0.92f, 0.52f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, -0.03f, 2.55f)
                curveToRelative(-0.1f, 0.47f, -0.62f, 0.67f, -1.04f, 0.45f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, -0.4f, -0.9f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, 0.01f, -1.69f)
                curveToRelative(-0.05f, -0.4f, 0.16f, -0.8f, 0.54f, -0.93f)
                close()
                moveToRelative(-3.03f, -3.7f)
                curveToRelative(0.17f, -0.42f, 0.66f, -0.6f, 1.03f, -0.35f)
                curveToRelative(0.73f, 0.5f, 1.35f, 1.14f, 1.84f, 1.88f)
                curveToRelative(0.26f, 0.38f, 0.05f, 0.9f, -0.4f, 1.04f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, -0.94f, -0.34f)
                curveToRelative(-0.34f, -0.48f, -0.75f, -0.9f, -1.22f, -1.25f)
                arcToRelative(0.84f, 0.84f, 0f, false, true, -0.31f, -0.99f)
                close()
            }
        }.build()
        return _CircleHintHalfVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHintHalfVertical16: ImageVector? = null
