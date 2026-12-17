package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HatGraduation20: ImageVector
    get() {
        if (_HatGraduation20 != null) {
            return _HatGraduation20!!
        }
        _HatGraduation20 = ImageVector.Builder(
            name = "HatGraduation20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 3.4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 0f)
                lineToRelative(7.25f, 4.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.86f)
                lineTo(16f, 10.01f)
                verticalLineToRelative(4.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, 0.35f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.03f, 0.03f)
                arcToRelative(3.61f, 3.61f, 0f, false, true, -0.38f, 0.32f)
                arcTo(9.1f, 9.1f, 0f, false, true, 10f, 17f)
                arcToRelative(9.1f, 9.1f, 0f, false, true, -5.74f, -2.05f)
                arcToRelative(3.56f, 3.56f, 0f, false, true, -0.08f, -0.07f)
                arcToRelative(0.53f, 0.53f, 0f, false, true, -0.18f, -0.4f)
                verticalLineToRelative(-4.48f)
                lineTo(2f, 8.86f)
                verticalLineToRelative(4.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.19f, 0.1f, -0.35f, 0.26f, -0.44f)
                lineTo(8.51f, 3.4f)
                close()
                moveToRelative(3f, 9.2f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 0f)
                lineTo(5f, 10.59f)
                verticalLineToRelative(3.69f)
                lineToRelative(0.17f, 0.14f)
                arcTo(8.1f, 8.1f, 0f, false, false, 10f, 16f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, 5f, -1.72f)
                verticalLineToRelative(-3.7f)
                lineToRelative(-3.5f, 2.02f)
                close()
                moveTo(11f, 4.27f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 0f)
                lineTo(2.5f, 8f)
                lineTo(9f, 11.73f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 0f)
                lineTo(17.5f, 8f)
                lineTo(11f, 4.27f)
                close()
            }
        }.build()
        return _HatGraduation20!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation20: ImageVector? = null
