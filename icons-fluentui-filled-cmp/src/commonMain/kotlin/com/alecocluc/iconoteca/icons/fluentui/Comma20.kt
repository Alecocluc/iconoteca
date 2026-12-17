package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Comma20: ImageVector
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
                arcToRelative(3.5f, 3.5f, 0f, true, false, -1.88f, 3.1f)
                curveToRelative(-0.23f, 0.87f, -0.56f, 1.6f, -0.95f, 2.18f)
                curveToRelative(-0.8f, 1.16f, -1.83f, 1.72f, -2.92f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(1.67f, 0f, 3.14f, -0.88f, 4.16f, -2.38f)
                curveToRelative(1f, -1.49f, 1.59f, -3.58f, 1.59f, -6.12f)
                close()
            }
        }.build()
        return _Comma20!!
    }

@Suppress("ObjectPropertyName")
private var _Comma20: ImageVector? = null
