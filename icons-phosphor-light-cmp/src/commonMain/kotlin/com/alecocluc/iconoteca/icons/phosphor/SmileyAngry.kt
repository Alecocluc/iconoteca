package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SmileyAngry: ImageVector
    get() {
        if (_SmileyAngry != null) {
            return _SmileyAngry!!
        }
        _SmileyAngry = ImageVector.Builder(
            name = "SmileyAngry",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 150f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 92f, 150f)
                close()
                moveToRelative(72f, -20f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 164f, 130f)
                close()
                moveToRelative(66f, -2f)
                arcTo(102f, 102f, 0f, true, true, 128f, 26f)
                arcTo(102.12f, 102.12f, 0f, false, true, 230f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(90f, 90f, 0f, true, false, -90f, 90f)
                arcTo(90.1f, 90.1f, 0f, false, false, 218f, 128f)
                close()
                moveTo(172.67f, 83f)
                lineTo(128f, 112.79f)
                lineTo(83.33f, 83f)
                arcToRelative(6f, 6f, 0f, false, false, -6.66f, 10f)
                lineToRelative(48f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 6.66f, 0f)
                lineToRelative(48f, -32f)
                arcToRelative(6f, 6f, 0f, true, false, -6.66f, -10f)
                close()
                moveToRelative(-17.35f, 96f)
                curveToRelative(-8.13f, -5.4f, -15.88f, -9f, -27.32f, -9f)
                reflectiveCurveToRelative(-19.19f, 3.6f, -27.32f, 9f)
                arcToRelative(6f, 6f, 0f, false, false, 6.64f, 10f)
                curveToRelative(6.67f, -4.43f, 12.19f, -7f, 20.68f, -7f)
                reflectiveCurveToRelative(14f, 2.57f, 20.68f, 7f)
                arcToRelative(5.94f, 5.94f, 0f, false, false, 3.31f, 1f)
                arcToRelative(6f, 6f, 0f, false, false, 3.33f, -11f)
                close()
            }
        }.build()
        return _SmileyAngry!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyAngry: ImageVector? = null
