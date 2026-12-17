package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Broom32: ImageVector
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
                moveTo(28.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.4f)
                lineToRelative(-9.33f, 9.35f)
                arcToRelative(7.34f, 7.34f, 0f, false, true, -0.66f, 9.66f)
                lineToRelative(-0.8f, 0.79f)
                lineTo(8.52f, 13.11f)
                lineToRelative(0.79f, -0.73f)
                arcToRelative(7.36f, 7.36f, 0f, false, true, 9.64f, -0.75f)
                lineTo(28.3f, 2.3f)
                close()
                moveTo(6.76f, 14.18f)
                lineToRelative(-4.18f, 1.9f)
                arcToRelative(1f, 1f, 0f, false, false, -0.3f, 1.62f)
                lineToRelative(12f, 12f)
                arcToRelative(1f, 1f, 0f, false, false, 1.62f, -0.3f)
                lineToRelative(1.9f, -4.18f)
                lineTo(6.77f, 14.19f)
                close()
            }
        }.build()
        return _Broom32!!
    }

@Suppress("ObjectPropertyName")
private var _Broom32: ImageVector? = null
