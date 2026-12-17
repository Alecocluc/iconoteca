package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Broom32: ImageVector
    get() {
        if (_Broom32 != null) {
            return _Broom32!!
        }
        _Broom32 = ImageVector.Builder(
            name = "Broom32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-9.8f, 9.8f)
                arcToRelative(7.29f, 7.29f, 0f, false, false, -10.05f, 0.45f)
                arcToRelative(7.67f, 7.67f, 0f, false, true, -2.42f, 1.9f)
                lineTo(2.62f, 16.1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.32f, 1.63f)
                lineTo(14.28f, 29.7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.63f, -0.32f)
                lineToRelative(1.81f, -4.23f)
                curveToRelative(0.39f, -0.9f, 1.1f, -1.63f, 1.9f, -2.39f)
                arcToRelative(7.3f, 7.3f, 0f, false, false, 0.44f, -10.12f)
                lineToRelative(9.8f, -9.79f)
                close()
                moveToRelative(-15.28f, 8.3f)
                arcToRelative(6.32f, 6.32f, 0f, false, true, 4.36f, 10.89f)
                curveToRelative(-0.36f, 0.34f, -0.73f, 0.7f, -1.08f, 1.1f)
                lineTo(8.9f, 14.18f)
                curveToRelative(0.4f, -0.35f, 0.78f, -0.72f, 1.13f, -1.09f)
                arcToRelative(6.3f, 6.3f, 0f, false, true, 4.55f, -1.93f)
                close()
                moveToRelative(-7.3f, 4.08f)
                curveToRelative(0.28f, -0.13f, 0.55f, -0.27f, 0.81f, -0.44f)
                lineToRelative(9.16f, 9.16f)
                arcToRelative(5.3f, 5.3f, 0f, false, false, -0.44f, 0.8f)
                lineTo(15f, 29f)
                lineTo(3f, 17.01f)
                lineToRelative(4.25f, -1.78f)
                close()
            }
        }.build()
        return _Broom32!!
    }

@Suppress("ObjectPropertyName")
private var _Broom32: ImageVector? = null
