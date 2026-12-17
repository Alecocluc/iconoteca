package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cloud20: ImageVector
    get() {
        if (_Cloud20 != null) {
            return _Cloud20!!
        }
        _Cloud20 = ImageVector.Builder(
            name = "Cloud20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                arcTo(3.33f, 3.33f, 0f, false, true, 18f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, true, 14.72f, 15f)
                horizontalLineTo(5.28f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 11.62f)
                arcToRelative(3.33f, 3.33f, 0f, false, true, 3.28f, -3.37f)
                horizontalLineToRelative(0.07f)
                curveTo(5.6f, 5.9f, 7.18f, 4f, 10f, 4f)
                close()
            }
        }.build()
        return _Cloud20!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud20: ImageVector? = null
