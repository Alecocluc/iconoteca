package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleShadow20: ImageVector
    get() {
        if (_CircleShadow20 != null) {
            return _CircleShadow20!!
        }
        _CircleShadow20 = ImageVector.Builder(
            name = "CircleShadow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 15.3f)
                curveToRelative(0.25f, -0.29f, 0.48f, -0.6f, 0.69f, -0.9f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, -0.7f)
                lineToRelative(3.1f, 3.1f)
                curveToRelative(0.18f, -0.37f, 0.33f, -0.75f, 0.45f, -1.15f)
                lineTo(14.4f, 9.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2.81f, 2.8f)
                arcToRelative(8.06f, 8.06f, 0f, false, false, 0.08f, -1.5f)
                lineToRelative(-3.34f, -3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2.41f, 2.4f)
                arcToRelative(8f, 8f, 0f, true, false, -9.7f, 9.71f)
                lineToRelative(-2.41f, -2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.71f)
                lineToRelative(3.35f, 3.34f)
                arcToRelative(7.99f, 7.99f, 0f, false, false, 1.5f, -0.08f)
                lineToRelative(-2.8f, -2.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.71f)
                lineToRelative(3.25f, 3.25f)
                curveToRelative(0.4f, -0.12f, 0.78f, -0.27f, 1.14f, -0.45f)
                lineToRelative(-3.1f, -3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, -0.7f)
                lineToRelative(3.3f, 3.29f)
                curveToRelative(0.3f, -0.21f, 0.61f, -0.44f, 0.9f, -0.7f)
                lineToRelative(-3.15f, -3.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(16f, 15.29f)
                close()
            }
        }.build()
        return _CircleShadow20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleShadow20: ImageVector? = null
