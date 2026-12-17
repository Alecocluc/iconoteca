package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonTag32: ImageVector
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
                moveTo(14f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
                moveToRelative(-8.5f, 6f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.47f, 0.94f, 2.94f, 2.76f, 4.1f)
                curveTo(8.56f, 27.25f, 11.12f, 28f, 14f, 28f)
                curveToRelative(1.39f, 0f, 2.7f, -0.18f, 3.9f, -0.49f)
                lineToRelative(1.6f, 1.6f)
                curveToRelative(-1.66f, 0.57f, -3.53f, 0.88f, -5.5f, 0.88f)
                curveToRelative(-3.2f, 0f, -6.14f, -0.82f, -8.32f, -2.2f)
                curveTo(3.52f, 26.4f, 2f, 24.39f, 2f, 21.99f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5.5f, 18f)
                horizontalLineToRelative(9.53f)
                lineToRelative(-0.03f, 0.5f)
                verticalLineTo(20f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(24.8f, 6.2f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, 0f, -3.4f)
                lineToRelative(-5.72f, -5.72f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, -0.58f)
                horizontalLineTo(18.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4.67f)
                arcToRelative(2f, 2f, 0f, false, false, 0.58f, 1.41f)
                lineToRelative(5.72f, 5.72f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, 3.4f, 0f)
                lineToRelative(4.1f, -4.1f)
                close()
                moveTo(20f, 21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _PersonTag32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTag32: ImageVector? = null
