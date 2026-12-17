package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tent48: ImageVector
    get() {
        if (_Tent48 != null) {
            return _Tent48!!
        }
        _Tent48 = ImageVector.Builder(
            name = "Tent48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 6.02f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.92f, 0f)
                curveToRelative(-2.99f, 3.59f, -8.9f, 7.85f, -12.29f, 9.75f)
                curveToRelative(-0.34f, 0.19f, -0.57f, 0.53f, -0.63f, 0.92f)
                lineTo(7.43f, 36.5f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(37.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-2.1f)
                lineToRelative(-2.73f, -19.81f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.63f, -0.92f)
                curveTo(33.9f, 13.87f, 28f, 9.6f, 25f, 6.02f)
                close()
                moveTo(17.8f, 36.5f)
                curveToRelative(2.1f, -3.05f, 4.26f, -6.97f, 6.21f, -13.15f)
                arcToRelative(48.79f, 48.79f, 0f, false, false, 6.21f, 13.15f)
                horizontalLineTo(17.8f)
                close()
            }
        }.build()
        return _Tent48!!
    }

@Suppress("ObjectPropertyName")
private var _Tent48: ImageVector? = null
