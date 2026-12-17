package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorLineAccent24: ImageVector
    get() {
        if (_ColorLineAccent24 != null) {
            return _ColorLineAccent24!!
        }
        _ColorLineAccent24 = ImageVector.Builder(
            name = "ColorLineAccent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 15.63f)
                arcToRelative(2f, 2f, 0f, false, false, 2.57f, 1.79f)
                lineToRelative(4.3f, -1.3f)
                curveToRelative(0.42f, -0.12f, 0.82f, -0.33f, 1.16f, -0.62f)
                horizontalLineToRelative(7.47f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.37f, 0.2f, -0.7f, 0.5f, -0.87f)
                close()
            }
        }.build()
        return _ColorLineAccent24!!
    }

@Suppress("ObjectPropertyName")
private var _ColorLineAccent24: ImageVector? = null
