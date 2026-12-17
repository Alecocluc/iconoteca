package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShieldSlash: ImageVector
    get() {
        if (_ShieldSlash != null) {
            return _ShieldSlash!!
        }
        _ShieldSlash = ImageVector.Builder(
            name = "ShieldSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.44f, 36f)
                arcToRelative(6f, 6f, 0f, false, false, -9.63f, 7f)
                arcTo(14f, 14f, 0f, false, false, 34f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 88.25f, 74.68f, 117.52f, 89.65f, 122.49f)
                arcToRelative(13.5f, 13.5f, 0f, false, false, 8.7f, 0f)
                curveToRelative(7.76f, -2.58f, 33.48f, -12.37f, 55.29f, -34.76f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 4.44f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, 4.44f, -10f)
                close()
                moveToRelative(76.12f, 189.93f)
                arcToRelative(1.57f, 1.57f, 0f, false, true, -1.13f, 0f)
                curveTo(113.84f, 221.38f, 46f, 194.8f, 46f, 114.79f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(4.62f)
                lineTo(179.55f, 193.62f)
                curveTo(159.54f, 214.44f, 135.72f, 223.52f, 128.56f, 225.89f)
                close()
                moveTo(222f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 19.38f, -3.67f, 37.37f, -10.92f, 53.47f)
                arcToRelative(6f, 6f, 0f, false, true, -11f, -4.93f)
                curveToRelative(6.55f, -14.54f, 9.87f, -30.87f, 9.87f, -48.54f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(98.52f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, -12f)
                horizontalLineTo(208f)
                arcTo(14f, 14f, 0f, false, true, 222f, 56f)
                close()
            }
        }.build()
        return _ShieldSlash!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldSlash: ImageVector? = null
