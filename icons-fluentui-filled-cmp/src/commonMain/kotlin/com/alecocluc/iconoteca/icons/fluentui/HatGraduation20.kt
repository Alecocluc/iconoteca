package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HatGraduation20: ImageVector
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
                moveTo(4f, 14.5f)
                verticalLineToRelative(-3.34f)
                lineToRelative(4f, 2.3f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 0f)
                lineToRelative(4f, -2.3f)
                verticalLineToRelative(3.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, 0.35f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.03f, 0.03f)
                arcToRelative(3.66f, 3.66f, 0f, false, true, -0.38f, 0.32f)
                arcTo(9.1f, 9.1f, 0f, false, true, 10f, 17f)
                arcToRelative(9.1f, 9.1f, 0f, false, true, -5.74f, -2.05f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -0.08f, -0.07f)
                lineToRelative(-0.02f, -0.03f)
                arcTo(0.51f, 0.51f, 0f, false, true, 4f, 14.5f)
                close()
                moveToRelative(14.75f, -6.07f)
                lineToRelative(-7.26f, 4.17f)
                arcToRelative(3f, 3f, 0f, false, true, -2.98f, 0f)
                lineTo(2f, 8.86f)
                verticalLineToRelative(4.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.2f, 0.1f, -0.36f, 0.26f, -0.44f)
                lineTo(8.51f, 3.4f)
                arcToRelative(3f, 3f, 0f, false, true, 2.98f, 0f)
                lineToRelative(7.26f, 4.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.86f)
                close()
            }
        }.build()
        return _HatGraduation20!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation20: ImageVector? = null
