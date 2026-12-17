package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.At: ImageVector
    get() {
        if (_At != null) {
            return _At!!
        }
        _At = ImageVector.Builder(
            name = "At",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcToRelative(102f, 102f, 0f, false, false, 0f, 204f)
                curveToRelative(21.13f, 0f, 43.31f, -6.35f, 59.32f, -17f)
                arcToRelative(6f, 6f, 0f, false, false, -6.65f, -10f)
                curveToRelative(-13.9f, 9.25f, -34.09f, 15f, -52.67f, 15f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                curveToRelative(0f, 29.58f, -13.78f, 34f, -22f, 34f)
                reflectiveCurveToRelative(-22f, -4.42f, -22f, -34f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(46f, 46f, 0f, true, false, 4.34f, 56.32f)
                curveTo(171.76f, 166.6f, 182f, 174f, 196f, 174f)
                curveToRelative(21.29f, 0f, 34f, -17.2f, 34f, -46f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 136f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 128f, 162f)
                close()
            }
        }.build()
        return _At!!
    }

@Suppress("ObjectPropertyName")
private var _At: ImageVector? = null
