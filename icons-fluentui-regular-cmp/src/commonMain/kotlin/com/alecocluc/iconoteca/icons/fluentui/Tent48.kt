package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tent48: ImageVector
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
                lineToRelative(-2.73f, 19.8f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(37.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-2.1f)
                lineToRelative(-2.73f, -19.8f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.63f, -0.92f)
                curveTo(33.9f, 13.87f, 28f, 9.6f, 25f, 6.02f)
                close()
                moveToRelative(8.23f, 30.45f)
                curveToRelative(-3.4f, -4.79f, -5.8f, -9.46f, -8.02f, -17.99f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.43f, 0f)
                curveToRelative(-2.45f, 9.6f, -5.37f, 14.37f, -8.05f, 18f)
                horizontalLineTo(9.96f)
                lineToRelative(2.6f, -18.84f)
                curveToRelative(3.25f, -1.9f, 8.26f, -5.52f, 11.48f, -8.94f)
                curveToRelative(3.22f, 3.42f, 8.23f, 7.03f, 11.49f, 8.94f)
                lineToRelative(2.6f, 18.83f)
                horizontalLineToRelative(-4.9f)
                close()
                moveToRelative(-3.03f, 0f)
                horizontalLineTo(17.8f)
                curveToRelative(2.1f, -3.04f, 4.25f, -6.95f, 6.2f, -13.12f)
                arcToRelative(48.79f, 48.79f, 0f, false, false, 6.2f, 13.12f)
                close()
            }
        }.build()
        return _Tent48!!
    }

@Suppress("ObjectPropertyName")
private var _Tent48: ImageVector? = null
