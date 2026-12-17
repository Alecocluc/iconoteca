package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationCheckmark48: ImageVector
    get() {
        if (_LocationCheckmark48 != null) {
            return _LocationCheckmark48!!
        }
        _LocationCheckmark48 = ImageVector.Builder(
            name = "LocationCheckmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, 21f)
                arcToRelative(16.93f, 16.93f, 0f, false, true, -4.02f, 10.98f)
                lineToRelative(-0.02f, 0.02f)
                horizontalLineTo(37f)
                lineTo(26.91f, 42.7f)
                arcToRelative(4f, 4f, 0f, false, true, -5.82f, 0f)
                lineTo(11f, 32f)
                horizontalLineToRelative(0.04f)
                lineToRelative(-0.02f, -0.02f)
                lineToRelative(-0.02f, -0.03f)
                arcTo(17.05f, 17.05f, 0f, false, true, 7f, 21f)
                arcToRelative(17f, 17f, 0f, false, true, 34f, 0f)
                close()
                moveToRelative(-8.37f, -5.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(20.75f, 23.73f)
                lineToRelative(-3.62f, -3.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(11f, -11f)
                close()
            }
        }.build()
        return _LocationCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCheckmark48: ImageVector? = null
