package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Beaker24: ImageVector
    get() {
        if (_Beaker24 != null) {
            return _Beaker24!!
        }
        _Beaker24 = ImageVector.Builder(
            name = "Beaker24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4.5f)
                verticalLineToRelative(6.24f)
                curveToRelative(0f, 0.37f, -0.1f, 0.74f, -0.27f, 1.07f)
                lineTo(7.53f, 14f)
                horizontalLineToRelative(8.93f)
                lineToRelative(-1.19f, -2.19f)
                curveToRelative(-0.18f, -0.33f, -0.27f, -0.7f, -0.27f, -1.07f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 16f, 3f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(8.27f, 11f)
                horizontalLineTo(6.73f)
                lineToRelative(-1.59f, 2.91f)
                arcTo(1.75f, 1.75f, 0f, false, false, 6.68f, 21f)
                horizontalLineToRelative(10.64f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.54f, -2.59f)
                lineToRelative(-1.59f, -2.91f)
                close()
            }
        }.build()
        return _Beaker24!!
    }

@Suppress("ObjectPropertyName")
private var _Beaker24: ImageVector? = null
