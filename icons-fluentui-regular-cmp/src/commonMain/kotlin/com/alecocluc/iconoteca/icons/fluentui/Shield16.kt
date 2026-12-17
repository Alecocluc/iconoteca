package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shield16: ImageVector
    get() {
        if (_Shield16 != null) {
            return _Shield16!!
        }
        _Shield16 = ImageVector.Builder(
            name = "Shield16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.65f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                arcTo(5.71f, 5.71f, 0f, false, false, 12.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.22f, -1.64f, 5.4f, -4.84f, 6.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0f)
                curveTo(4.64f, 12.91f, 3f, 10.72f, 3f, 7.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(1.53f, 0f, 2.9f, -0.61f, 4.15f, -1.85f)
                close()
                moveTo(8f, 3.19f)
                arcToRelative(6.65f, 6.65f, 0f, false, true, -4f, 1.8f)
                verticalLineTo(7.5f)
                curveToRelative(0f, 1.43f, 0.36f, 2.57f, 1.02f, 3.45f)
                curveToRelative(0.64f, 0.85f, 1.61f, 1.54f, 2.98f, 2.02f)
                arcToRelative(6.13f, 6.13f, 0f, false, false, 2.98f, -2.02f)
                arcTo(5.57f, 5.57f, 0f, false, false, 12f, 7.5f)
                verticalLineTo(4.98f)
                arcToRelative(6.64f, 6.64f, 0f, false, true, -4f, -1.8f)
                close()
            }
        }.build()
        return _Shield16!!
    }

@Suppress("ObjectPropertyName")
private var _Shield16: ImageVector? = null
