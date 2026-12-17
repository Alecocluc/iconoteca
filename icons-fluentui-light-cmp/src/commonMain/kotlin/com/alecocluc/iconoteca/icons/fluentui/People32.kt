package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.People32: ImageVector
    get() {
        if (_People32 != null) {
            return _People32!!
        }
        _People32 = ImageVector.Builder(
            name = "People32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveTo(10.5f, 5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveToRelative(9.5f, 7f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(3f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(5f, 18f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                curveToRelative(0f, 1.12f, 0.42f, 2.63f, 1.72f, 3.86f)
                curveTo(5.02f, 26.1f, 7.16f, 27f, 10.5f, 27f)
                curveToRelative(3.34f, 0f, 5.48f, -0.9f, 6.78f, -2.14f)
                arcTo(5.37f, 5.37f, 0f, false, false, 19f, 21f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(-2f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 0.88f, -0.33f, 2.12f, -1.4f, 3.14f)
                curveToRelative(-1.08f, 1.01f, -2.94f, 1.86f, -6.1f, 1.86f)
                curveToRelative(-3.16f, 0f, -5.02f, -0.85f, -6.1f, -1.86f)
                arcTo(4.37f, 4.37f, 0f, false, true, 3f, 21f)
                close()
                moveToRelative(16.96f, 2.59f)
                curveToRelative(-0.12f, 0.3f, -0.28f, 0.6f, -0.46f, 0.9f)
                curveToRelative(0.93f, 0.32f, 2.08f, 0.51f, 3.5f, 0.51f)
                curveToRelative(2.84f, 0f, 4.6f, -0.78f, 5.65f, -1.76f)
                arcTo(3.97f, 3.97f, 0f, false, false, 30f, 20.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-8.15f)
                curveToRelative(0.27f, 0.3f, 0.5f, 0.64f, 0.68f, 1f)
                horizontalLineToRelative(7.47f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                arcToRelative(3f, 3f, 0f, false, true, -1.03f, 2f)
                curveToRelative(-0.82f, 0.78f, -2.31f, 1.5f, -4.97f, 1.5f)
                arcToRelative(10f, 10f, 0f, false, true, -3.04f, -0.41f)
                close()
            }
        }.build()
        return _People32!!
    }

@Suppress("ObjectPropertyName")
private var _People32: ImageVector? = null
