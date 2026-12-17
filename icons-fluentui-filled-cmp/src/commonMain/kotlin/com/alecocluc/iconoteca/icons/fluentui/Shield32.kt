package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Shield32: ImageVector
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
                moveTo(16.55f, 2.17f)
                arcToRelative(1f, 1f, 0f, false, false, -1.1f, 0f)
                arcTo(25.23f, 25.23f, 0f, false, true, 3.9f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 1f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.88f, 2.12f, 7.17f, 4.7f, 9.55f)
                curveToRelative(2.57f, 2.37f, 5.74f, 3.97f, 8.12f, 4.41f)
                lineTo(16f, 30f)
                lineToRelative(0.18f, -0.04f)
                curveToRelative(2.38f, -0.44f, 5.55f, -2.04f, 8.12f, -4.41f)
                curveTo(26.88f, 23.17f, 29f, 19.88f, 29f, 16f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, -1f)
                arcToRelative(25.23f, 25.23f, 0f, false, true, -11.55f, -4.33f)
                close()
            }
        }.build()
        return _Shield32!!
    }

@Suppress("ObjectPropertyName")
private var _Shield32: ImageVector? = null
