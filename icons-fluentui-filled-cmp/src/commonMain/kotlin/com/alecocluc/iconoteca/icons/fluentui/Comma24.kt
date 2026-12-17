package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Comma24: ImageVector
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
                moveTo(14.2f, 12.34f)
                arcToRelative(4f, 4f, 0f, true, true, 1.77f, -3.87f)
                curveToRelative(0.36f, 1.8f, 0.5f, 3.95f, -0.21f, 5.9f)
                curveToRelative(-0.77f, 2.09f, -2.47f, 3.8f, -5.5f, 4.6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.51f, -1.94f)
                curveToRelative(2.46f, -0.64f, 3.6f, -1.93f, 4.13f, -3.35f)
                curveToRelative(0.16f, -0.43f, 0.26f, -0.88f, 0.32f, -1.34f)
                close()
            }
        }.build()
        return _Comma24!!
    }

@Suppress("ObjectPropertyName")
private var _Comma24: ImageVector? = null
