package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Accessibility16: ImageVector
    get() {
        if (_Accessibility16 != null) {
            return _Accessibility16!!
        }
        _Accessibility16 = ImageVector.Builder(
            name = "Accessibility16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
                moveTo(8f, 1f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.19f, 2.77f)
                lineTo(4.2f, 3.12f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -2.08f, 0.87f)
                curveToRelative(-0.33f, 0.81f, 0.06f, 1.74f, 0.87f, 2.07f)
                lineToRelative(2.01f, 0.8f)
                verticalLineToRelative(2.4f)
                lineToRelative(-1.81f, 3.4f)
                arcToRelative(1.6f, 1.6f, 0f, true, false, 2.8f, 1.5f)
                lineTo(8f, 10.39f)
                lineToRelative(2f, 3.77f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, 2.81f, -1.5f)
                lineTo(11f, 9.26f)
                verticalLineToRelative(-2.4f)
                lineToRelative(2f, -0.8f)
                curveToRelative(0.82f, -0.33f, 1.21f, -1.26f, 0.88f, -2.07f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -2.08f, -0.87f)
                lineToRelative(-1.61f, 0.65f)
                arcTo(2.26f, 2.26f, 0f, false, false, 8f, 1f)
                close()
                moveTo(3.05f, 4.37f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.77f, -0.33f)
                lineToRelative(3.43f, 1.39f)
                arcToRelative(2f, 2f, 0f, false, false, 1.5f, 0f)
                lineToRelative(3.43f, -1.39f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.77f, 0.33f)
                curveToRelative(0.13f, 0.3f, -0.02f, 0.64f, -0.32f, 0.76f)
                lineToRelative(-2f, 0.81f)
                arcToRelative(1f, 1f, 0f, false, false, -0.63f, 0.93f)
                verticalLineToRelative(2.38f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, 0.47f)
                lineToRelative(1.81f, 3.41f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -1.04f, 0.56f)
                lineToRelative(-2f, -3.77f)
                arcToRelative(1f, 1f, 0f, false, false, -1.77f, 0f)
                lineToRelative(-2f, 3.77f)
                arcToRelative(0.6f, 0.6f, 0f, true, true, -1.05f, -0.56f)
                lineToRelative(1.81f, -3.4f)
                arcTo(1f, 1f, 0f, false, false, 6f, 9.24f)
                verticalLineTo(6.87f)
                arcToRelative(1f, 1f, 0f, false, false, -0.63f, -0.93f)
                lineToRelative(-2f, -0.8f)
                arcToRelative(0.58f, 0.58f, 0f, false, true, -0.32f, -0.77f)
                close()
            }
        }.build()
        return _Accessibility16!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility16: ImageVector? = null
