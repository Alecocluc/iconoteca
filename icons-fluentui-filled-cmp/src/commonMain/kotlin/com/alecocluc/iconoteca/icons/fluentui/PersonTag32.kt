package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonTag32: ImageVector
    get() {
        if (_PersonTag32 != null) {
            return _PersonTag32!!
        }
        _PersonTag32 = ImageVector.Builder(
            name = "PersonTag32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 9f)
                arcTo(7f, 7f, 0f, true, true, 7f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveTo(2f, 21.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5.5f, 18f)
                horizontalLineToRelative(9.53f)
                curveToRelative(-0.02f, 0.16f, -0.03f, 0.33f, -0.03f, 0.5f)
                verticalLineToRelative(4.67f)
                curveToRelative(0f, 0.93f, 0.37f, 1.82f, 1.02f, 2.47f)
                lineToRelative(3.48f, 3.48f)
                curveToRelative(-1.66f, 0.56f, -3.53f, 0.87f, -5.5f, 0.87f)
                curveToRelative(-3.2f, 0f, -6.14f, -0.82f, -8.32f, -2.2f)
                curveTo(3.52f, 26.4f, 2f, 24.39f, 2f, 21.99f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(28.3f, 4.7f)
                lineToRelative(-4.1f, 4.1f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -3.4f, 0f)
                lineToRelative(-5.72f, -5.72f)
                arcToRelative(2f, 2f, 0f, false, true, -0.58f, -1.41f)
                verticalLineTo(18.5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.67f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.58f)
                lineToRelative(5.72f, 5.72f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 0f, 3.4f)
                close()
                moveTo(20f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _PersonTag32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTag32: ImageVector? = null
