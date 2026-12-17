package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Accessibility32: ImageVector
    get() {
        if (_Accessibility32 != null) {
            return _Accessibility32!!
        }
        _Accessibility32 = ImageVector.Builder(
            name = "Accessibility32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(16f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.32f, 5.75f)
                lineToRelative(-4.6f, -1.58f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, -2f, 5.8f)
                lineTo(11f, 14.03f)
                verticalLineToRelative(3.76f)
                arcToRelative(1f, 1f, 0f, false, true, -0.1f, 0.44f)
                lineToRelative(-3.6f, 7.36f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, 5.53f, 2.7f)
                lineToRelative(3.17f, -6.5f)
                lineToRelative(3.16f, 6.5f)
                arcToRelative(3.07f, 3.07f, 0f, true, false, 5.53f, -2.7f)
                lineToRelative(-3.59f, -7.35f)
                arcToRelative(1f, 1f, 0f, false, true, -0.1f, -0.44f)
                verticalLineToRelative(-3.77f)
                lineToRelative(5.93f, -2.04f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, -2f, -5.81f)
                lineToRelative(-4.6f, 1.58f)
                arcTo(4.5f, 4.5f, 0f, false, false, 16f, 2f)
                close()
                moveTo(5.06f, 8.72f)
                curveToRelative(0.2f, -0.56f, 0.8f, -0.85f, 1.36f, -0.66f)
                lineToRelative(7.63f, 2.62f)
                arcToRelative(6f, 6f, 0f, false, false, 3.9f, 0f)
                lineToRelative(7.63f, -2.62f)
                arcToRelative(1.07f, 1.07f, 0f, false, true, 0.7f, 2.03f)
                lineTo(20f, 12.24f)
                curveToRelative(-0.6f, 0.21f, -1.01f, 0.78f, -1.01f, 1.42f)
                verticalLineToRelative(4.13f)
                curveToRelative(0f, 0.45f, 0.1f, 0.9f, 0.3f, 1.31f)
                lineToRelative(3.6f, 7.36f)
                arcToRelative(1.07f, 1.07f, 0f, true, true, -1.94f, 0.94f)
                lineToRelative(-3.16f, -6.5f)
                arcToRelative(2f, 2f, 0f, false, false, -3.6f, 0f)
                lineToRelative(-3.17f, 6.5f)
                arcToRelative(1.07f, 1.07f, 0f, true, true, -1.93f, -0.94f)
                lineToRelative(3.6f, -7.37f)
                arcToRelative(3f, 3f, 0f, false, false, 0.3f, -1.31f)
                verticalLineToRelative(-4.12f)
                curveToRelative(0f, -0.64f, -0.4f, -1.2f, -1.01f, -1.42f)
                lineTo(5.72f, 10.1f)
                curveToRelative(-0.56f, -0.2f, -0.85f, -0.8f, -0.66f, -1.37f)
                close()
            }
        }.build()
        return _Accessibility32!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility32: ImageVector? = null
