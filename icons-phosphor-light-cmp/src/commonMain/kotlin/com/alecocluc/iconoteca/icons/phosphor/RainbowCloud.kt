package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.RainbowCloud: ImageVector
    get() {
        if (_RainbowCloud != null) {
            return _RainbowCloud!!
        }
        _RainbowCloud = ImageVector.Builder(
            name = "RainbowCloud",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 114f)
                arcToRelative(46.18f, 46.18f, 0f, false, false, -43.35f, 30.59f)
                arcToRelative(30f, 30f, 0f, false, false, -4.65f, -0.37f)
                curveToRelative(-16.54f, 0f, -30f, 13.86f, -30f, 30.89f)
                reflectiveCurveTo(135.46f, 206f, 152f, 206f)
                horizontalLineToRelative(48f)
                arcToRelative(46f, 46f, 0f, false, false, 0f, -92f)
                close()
                moveToRelative(0f, 80f)
                horizontalLineTo(152f)
                curveToRelative(-9.93f, 0f, -18f, -8.47f, -18f, -18.89f)
                reflectiveCurveToRelative(8.07f, -18.89f, 18f, -18.89f)
                arcToRelative(17.12f, 17.12f, 0f, false, true, 6.53f, 1.28f)
                arcToRelative(6f, 6f, 0f, false, false, 8.16f, -4.35f)
                arcTo(34f, 34f, 0f, true, true, 200f, 194f)
                close()
                moveTo(22f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(160f)
                arcTo(102f, 102f, 0f, false, true, 183.11f, 86.87f)
                arcToRelative(6f, 6f, 0f, true, true, -8.37f, 8.61f)
                arcTo(90f, 90f, 0f, false, false, 22f, 160f)
                close()
                moveToRelative(90f, -58f)
                arcToRelative(58.07f, 58.07f, 0f, false, false, -58f, 58f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(160f)
                arcToRelative(70f, 70f, 0f, false, true, 111.42f, -56.43f)
                arcToRelative(6f, 6f, 0f, true, true, -7.11f, 9.66f)
                arcTo(57.5f, 57.5f, 0f, false, false, 112f, 102f)
                close()
                moveToRelative(6f, 32.7f)
                arcToRelative(26.59f, 26.59f, 0f, false, false, -6f, -0.7f)
                arcToRelative(26f, 26f, 0f, false, false, -26f, 26f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(160f)
                arcToRelative(38f, 38f, 0f, false, true, 46.81f, -37f)
                arcTo(6f, 6f, 0f, true, true, 118f, 134.7f)
                close()
            }
        }.build()
        return _RainbowCloud!!
    }

@Suppress("ObjectPropertyName")
private var _RainbowCloud: ImageVector? = null
