package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleHintHalfVertical16: ImageVector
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
                moveTo(8.05f, 1f)
                curveToRelative(0.53f, 0f, 1.04f, 0.06f, 1.54f, 0.17f)
                curveToRelative(0.29f, 0.07f, 0.43f, 0.38f, 0.32f, 0.65f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.61f, 0.31f)
                arcToRelative(6f, 6f, 0f, true, false, -0.03f, 11.75f)
                curveToRelative(0.26f, -0.06f, 0.53f, 0.08f, 0.62f, 0.33f)
                curveToRelative(0.09f, 0.27f, -0.06f, 0.57f, -0.34f, 0.63f)
                arcTo(7f, 7f, 0f, true, true, 8.05f, 1f)
                close()
                moveToRelative(4.98f, 10.35f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 0.69f, -0.18f)
                curveToRelative(0.24f, 0.13f, 0.33f, 0.44f, 0.18f, 0.67f)
                arcToRelative(7.03f, 7.03f, 0f, false, true, -2.18f, 2.12f)
                arcToRelative(0.47f, 0.47f, 0f, false, true, -0.7f, -0.27f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 0.24f, -0.62f)
                curveToRelative(0.7f, -0.45f, 1.3f, -1.03f, 1.77f, -1.72f)
                close()
                moveToRelative(1.25f, -5.15f)
                curveToRelative(0.27f, -0.1f, 0.56f, 0.06f, 0.62f, 0.34f)
                arcToRelative(7f, 7f, 0f, false, true, -0.06f, 3.15f)
                arcToRelative(0.48f, 0.48f, 0f, false, true, -0.7f, 0.29f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.25f, -0.6f)
                arcToRelative(6.01f, 6.01f, 0f, false, false, 0.04f, -2.56f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 0.35f, -0.62f)
                close()
                moveToRelative(-3.21f, -3.9f)
                curveToRelative(0.11f, -0.28f, 0.44f, -0.4f, 0.69f, -0.24f)
                curveToRelative(0.92f, 0.58f, 1.7f, 1.37f, 2.26f, 2.3f)
                curveToRelative(0.17f, 0.26f, 0.02f, 0.6f, -0.27f, 0.7f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.61f, -0.24f)
                arcToRelative(6.03f, 6.03f, 0f, false, false, -1.85f, -1.87f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.22f, -0.65f)
                close()
            }
        }.build()
        return _CircleHintHalfVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHintHalfVertical16: ImageVector? = null
