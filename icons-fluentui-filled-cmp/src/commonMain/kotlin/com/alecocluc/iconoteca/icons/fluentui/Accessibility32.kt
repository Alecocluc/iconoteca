package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Accessibility32: ImageVector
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
                moveTo(16f, 9f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
                moveTo(7.07f, 6.17f)
                arcToRelative(3.07f, 3.07f, 0f, true, false, -2f, 5.8f)
                lineToRelative(5.6f, 1.93f)
                curveToRelative(0.2f, 0.07f, 0.33f, 0.26f, 0.33f, 0.48f)
                verticalLineToRelative(3.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.22f)
                lineTo(7.3f, 25.58f)
                arcToRelative(3.07f, 3.07f, 0f, true, false, 5.52f, 2.7f)
                lineToRelative(2.72f, -5.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, 0f)
                lineToRelative(2.71f, 5.57f)
                arcToRelative(3.07f, 3.07f, 0f, true, false, 5.53f, -2.69f)
                lineToRelative(-3.64f, -7.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, -0.22f)
                verticalLineToRelative(-3.52f)
                curveToRelative(0f, -0.22f, 0.14f, -0.4f, 0.34f, -0.48f)
                lineToRelative(5.59f, -1.92f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, -2f, -5.81f)
                lineToRelative(-2.98f, 1.02f)
                curveToRelative(-0.52f, 0.18f, -0.9f, 0.55f, -1.14f, 0.97f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -9.62f, 0f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, -1.14f, -0.97f)
                lineTo(7.07f, 6.17f)
                close()
            }
        }.build()
        return _Accessibility32!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility32: ImageVector? = null
