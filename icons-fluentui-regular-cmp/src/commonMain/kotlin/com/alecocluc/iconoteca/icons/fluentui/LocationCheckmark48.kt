package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationCheckmark48: ImageVector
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
                moveTo(32.63f, 15.38f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(20.75f, 23.73f)
                lineToRelative(-3.62f, -3.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(11f, -11f)
                close()
                moveToRelative(-5.72f, 27.33f)
                lineTo(37f, 32f)
                horizontalLineToRelative(-0.04f)
                lineToRelative(0.02f, -0.02f)
                lineToRelative(0.02f, -0.03f)
                arcTo(17.05f, 17.05f, 0f, false, false, 41f, 21f)
                arcToRelative(17f, 17f, 0f, true, false, -30f, 10.95f)
                lineToRelative(0.02f, 0.03f)
                lineToRelative(0.02f, 0.02f)
                horizontalLineTo(11f)
                lineToRelative(10.09f, 10.7f)
                arcToRelative(4f, 4f, 0f, false, false, 5.82f, 0f)
                close()
                moveTo(38.5f, 21f)
                curveToRelative(0f, 3.58f, -1.3f, 6.85f, -3.44f, 9.38f)
                lineToRelative(-0.31f, 0.36f)
                lineTo(25.09f, 41f)
                curveToRelative(-0.59f, 0.63f, -1.59f, 0.63f, -2.18f, 0f)
                lineToRelative(-9.66f, -10.25f)
                lineToRelative(-0.3f, -0.36f)
                arcTo(14.5f, 14.5f, 0f, true, true, 38.5f, 21f)
                close()
            }
        }.build()
        return _LocationCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCheckmark48: ImageVector? = null
