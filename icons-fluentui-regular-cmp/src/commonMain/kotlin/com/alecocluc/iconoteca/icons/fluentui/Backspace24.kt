package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Backspace24: ImageVector
    get() {
        if (_Backspace24 != null) {
            return _Backspace24!!
        }
        _Backspace24 = ImageVector.Builder(
            name = "Backspace24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 4f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.24f, 3.07f)
                lineToRelative(0.01f, 0.18f)
                verticalLineToRelative(9.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.77f, 0f, -1.5f, -0.27f, -2.09f, -0.76f)
                lineToRelative(-0.15f, -0.13f)
                lineToRelative(-5f, -4.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.11f, -4.6f)
                lineTo(3f, 9.64f)
                lineToRelative(5f, -4.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.03f, -0.88f)
                lineToRelative(0.2f, -0.01f)
                horizontalLineToRelative(8.51f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.4f, 0f, -0.77f, 0.13f, -1.08f, 0.37f)
                lineToRelative(-0.13f, 0.11f)
                lineToRelative(-5f, 4.75f)
                lineToRelative(-0.06f, 0.06f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.05f, 2.36f)
                lineToRelative(0.12f, 0.12f)
                lineToRelative(5f, 4.75f)
                curveToRelative(0.28f, 0.27f, 0.64f, 0.43f, 1.03f, 0.47f)
                lineToRelative(0.17f, 0.01f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.92f, -0.7f, -1.67f, -1.6f, -1.74f)
                lineToRelative(-0.15f, -0.01f)
                close()
                moveToRelative(-7.3f, 2.9f)
                lineToRelative(0.08f, 0.07f)
                lineTo(14f, 10.94f)
                lineToRelative(2.47f, -2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineTo(15.06f, 12f)
                lineToRelative(2.47f, 2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineTo(14f, 13.06f)
                lineToRelative(-2.47f, 2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineTo(12.94f, 12f)
                lineToRelative(-2.47f, -2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.13f)
                close()
            }
        }.build()
        return _Backspace24!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace24: ImageVector? = null
