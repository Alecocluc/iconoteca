package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Triangle12: ImageVector
    get() {
        if (_Triangle12 != null) {
            return _Triangle12!!
        }
        _Triangle12 = ImageVector.Builder(
            name = "Triangle12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.79f, 1.46f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -1.58f, 0f)
                lineTo(1.12f, 8.63f)
                arcTo(0.92f, 0.92f, 0f, false, false, 1.91f, 10f)
                horizontalLineTo(10.09f)
                curveToRelative(0.7f, 0f, 1.14f, -0.76f, 0.79f, -1.37f)
                lineToRelative(-4.1f, -7.17f)
                close()
            }
        }.build()
        return _Triangle12!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle12: ImageVector? = null
