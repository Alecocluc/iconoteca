package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Comma24: ImageVector
    get() {
        if (_Comma24 != null) {
            return _Comma24!!
        }
        _Comma24 = ImageVector.Builder(
            name = "Comma24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.62f, 12.02f)
                arcToRelative(4f, 4f, 0f, true, true, 1.35f, -3.48f)
                curveToRelative(0.36f, 1.81f, 0.36f, 3.97f, -0.46f, 5.9f)
                curveToRelative(-0.86f, 2.04f, -2.6f, 3.76f, -5.57f, 4.54f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.38f, -1.46f)
                curveToRelative(2.53f, -0.66f, 3.9f, -2.06f, 4.57f, -3.66f)
                curveToRelative(0.24f, -0.59f, 0.4f, -1.2f, 0.49f, -1.84f)
                close()
            }
        }.build()
        return _Comma24!!
    }

@Suppress("ObjectPropertyName")
private var _Comma24: ImageVector? = null
