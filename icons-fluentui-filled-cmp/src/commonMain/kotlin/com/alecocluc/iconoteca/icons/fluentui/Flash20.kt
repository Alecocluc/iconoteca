package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flash20: ImageVector
    get() {
        if (_Flash20 != null) {
            return _Flash20!!
        }
        _Flash20 = ImageVector.Builder(
            name = "Flash20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.21f, 2f)
                curveToRelative(-0.47f, 0f, -0.89f, 0.31f, -1.02f, 0.77f)
                lineToRelative(-2.25f, 7.87f)
                curveToRelative(-0.2f, 0.68f, 0.32f, 1.36f, 1.02f, 1.36f)
                horizontalLineToRelative(1.27f)
                lineToRelative(-1.17f, 4.68f)
                curveToRelative(-0.26f, 1.05f, 1.04f, 1.78f, 1.8f, 1f)
                lineToRelative(8.67f, -8.86f)
                curveToRelative(0.65f, -0.68f, 0.19f, -1.82f, -0.76f, -1.82f)
                horizontalLineTo(12.2f)
                lineToRelative(1.26f, -3.6f)
                curveToRelative(0.23f, -0.69f, -0.28f, -1.4f, -1f, -1.4f)
                horizontalLineTo(7.2f)
                close()
            }
        }.build()
        return _Flash20!!
    }

@Suppress("ObjectPropertyName")
private var _Flash20: ImageVector? = null
