package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Comma20: ImageVector
    get() {
        if (_Comma20 != null) {
            return _Comma20!!
        }
        _Comma20 = ImageVector.Builder(
            name = "Comma20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 7.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -1.28f, 2.7f)
                arcToRelative(7.78f, 7.78f, 0f, false, true, -1.24f, 2.89f)
                arcTo(4.26f, 4.26f, 0f, false, true, 7.5f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveToRelative(1.7f, 0f, 3.22f, -0.84f, 4.3f, -2.32f)
                curveToRelative(1.07f, -1.48f, 1.7f, -3.6f, 1.7f, -6.18f)
                close()
            }
        }.build()
        return _Comma20!!
    }

@Suppress("ObjectPropertyName")
private var _Comma20: ImageVector? = null
