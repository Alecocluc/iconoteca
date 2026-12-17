package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HatGraduation16: ImageVector
    get() {
        if (_HatGraduation16 != null) {
            return _HatGraduation16!!
        }
        _HatGraduation16 = ImageVector.Builder(
            name = "HatGraduation16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.63f, 2.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.74f, 0f)
                lineToRelative(5.4f, 3.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.01f, 0.83f)
                lineTo(9.4f, 10.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.8f, 0f)
                lineTo(2f, 7.35f)
                verticalLineToRelative(3.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.23f, -0.47f)
                lineToRelative(5.4f, -3.53f)
                close()
                moveTo(3f, 11.5f)
                verticalLineTo(9.23f)
                lineToRelative(3.04f, 2.05f)
                curveToRelative(1.18f, 0.8f, 2.74f, 0.8f, 3.92f, 0f)
                lineTo(13f, 9.23f)
                verticalLineToRelative(2.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, 0.32f)
                lineToRelative(-0.38f, -0.32f)
                lineToRelative(0.38f, 0.32f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.03f, 0.03f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -0.32f, 0.32f)
                arcTo(6.57f, 6.57f, 0f, false, true, 8f, 14f)
                arcToRelative(6.57f, 6.57f, 0f, false, true, -4.53f, -1.82f)
                arcToRelative(5.42f, 5.42f, 0f, false, true, -0.32f, -0.32f)
                lineToRelative(-0.02f, -0.03f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(0.38f, -0.33f)
                lineToRelative(-0.38f, 0.32f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 11.5f)
                close()
            }
        }.build()
        return _HatGraduation16!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation16: ImageVector? = null
