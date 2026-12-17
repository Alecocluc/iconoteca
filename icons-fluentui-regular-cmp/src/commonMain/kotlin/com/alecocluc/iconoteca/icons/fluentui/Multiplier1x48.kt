package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier1x48: ImageVector
    get() {
        if (_Multiplier1x48 != null) {
            return _Multiplier1x48!!
        }
        _Multiplier1x48 = ImageVector.Builder(
            name = "Multiplier1x48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 15.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.32f, -0.64f)
                lineToRelative(-0.02f, 0.03f)
                arcToRelative(10.19f, 10.19f, 0f, false, true, -0.34f, 0.51f)
                curveToRelative(-0.23f, 0.35f, -0.58f, 0.82f, -1f, 1.33f)
                arcToRelative(9.67f, 9.67f, 0f, false, true, -3.09f, 2.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.04f, 2.28f)
                arcTo(10.77f, 10.77f, 0f, false, false, 17f, 18.92f)
                verticalLineToRelative(13.83f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineToRelative(-17.5f)
                close()
                moveToRelative(6.63f, 9.12f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineTo(27.23f, 29f)
                lineToRelative(-2.86f, 2.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(29f, 30.77f)
                lineToRelative(2.87f, 2.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(30.77f, 29f)
                lineToRelative(2.86f, -2.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(29f, 27.23f)
                lineToRelative(-2.87f, -2.86f)
                close()
            }
        }.build()
        return _Multiplier1x48!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x48: ImageVector? = null
