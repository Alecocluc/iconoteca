package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Box24: ImageVector
    get() {
        if (_Box24 != null) {
            return _Box24!!
        }
        _Box24 = ImageVector.Builder(
            name = "Box24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.6f, 2.51f)
                curveToRelative(0.9f, -0.36f, 1.9f, -0.36f, 2.8f, 0f)
                lineToRelative(7.5f, 3.04f)
                curveToRelative(0.67f, 0.27f, 1.1f, 0.91f, 1.1f, 1.62f)
                verticalLineToRelative(9.66f)
                curveToRelative(0f, 0.71f, -0.43f, 1.35f, -1.1f, 1.62f)
                lineToRelative(-7.5f, 3.04f)
                curveToRelative(-0.9f, 0.37f, -1.9f, 0.37f, -2.8f, 0f)
                lineToRelative(-7.5f, -3.04f)
                curveToRelative(-0.67f, -0.27f, -1.1f, -0.91f, -1.1f, -1.62f)
                verticalLineTo(7.17f)
                curveToRelative(0f, -0.7f, 0.43f, -1.35f, 1.1f, -1.62f)
                lineToRelative(7.5f, -3.04f)
                close()
                moveToRelative(2.25f, 1.4f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -1.7f, 0f)
                lineToRelative(-1.9f, 0.77f)
                lineToRelative(7.52f, 2.93f)
                lineToRelative(2.67f, -1.03f)
                lineToRelative(-6.6f, -2.68f)
                close()
                moveToRelative(1.84f, 4.5f)
                lineTo(7.21f, 5.5f)
                lineTo(4.6f, 6.56f)
                lineTo(12f, 9.45f)
                lineToRelative(2.7f, -1.04f)
                close()
                moveTo(3.5f, 16.83f)
                curveToRelative(0f, 0.1f, 0.06f, 0.2f, 0.16f, 0.23f)
                lineToRelative(7.5f, 3.04f)
                lineToRelative(0.09f, 0.04f)
                verticalLineToRelative(-9.38f)
                lineTo(3.5f, 7.75f)
                verticalLineToRelative(9.08f)
                close()
                moveToRelative(9.35f, 3.27f)
                lineToRelative(7.5f, -3.04f)
                curveToRelative(0.09f, -0.04f, 0.15f, -0.13f, 0.15f, -0.23f)
                verticalLineTo(7.77f)
                lineToRelative(-7.75f, 3f)
                verticalLineToRelative(9.37f)
                lineToRelative(0.1f, -0.04f)
                close()
            }
        }.build()
        return _Box24!!
    }

@Suppress("ObjectPropertyName")
private var _Box24: ImageVector? = null
