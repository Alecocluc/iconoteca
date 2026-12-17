package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shield32: ImageVector
    get() {
        if (_Shield32 != null) {
            return _Shield32!!
        }
        _Shield32 = ImageVector.Builder(
            name = "Shield32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.45f, 2.17f)
                arcToRelative(1f, 1f, 0f, false, true, 1.1f, 0f)
                arcTo(25.23f, 25.23f, 0f, false, false, 28.1f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 1f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.88f, -2.12f, 7.17f, -4.7f, 9.55f)
                curveToRelative(-2.57f, 2.37f, -5.74f, 3.97f, -8.12f, 4.41f)
                lineTo(16f, 30f)
                lineToRelative(-0.18f, -0.04f)
                curveToRelative(-2.38f, -0.44f, -5.55f, -2.04f, -8.12f, -4.41f)
                curveTo(5.12f, 23.17f, 3f, 19.88f, 3f, 16f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, -1f)
                curveToRelative(4.79f, -0.47f, 8.63f, -2.39f, 11.55f, -4.33f)
                close()
                moveTo(5f, 8.39f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.12f, 1.71f, 5.92f, 4.06f, 8.08f)
                curveToRelative(2.27f, 2.1f, 5f, 3.47f, 6.94f, 3.88f)
                arcToRelative(16.25f, 16.25f, 0f, false, false, 6.94f, -3.88f)
                curveTo(25.28f, 21.92f, 27f, 19.12f, 27f, 16f)
                verticalLineTo(8.39f)
                arcToRelative(27.2f, 27.2f, 0f, false, true, -11f, -4.2f)
                arcTo(27.2f, 27.2f, 0f, false, true, 5f, 8.4f)
                close()
            }
        }.build()
        return _Shield32!!
    }

@Suppress("ObjectPropertyName")
private var _Shield32: ImageVector? = null
