package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tether: ImageVector
    get() {
        if (_Tether != null) {
            return _Tether!!
        }
        _Tether = ImageVector.Builder(
            name = "Tether",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.7538f, 10.5176f)
                curveToRelative(0f, 0.6251f, -2.2379f, 1.1483f, -5.2381f, 1.2812f)
                lineToRelative(0.0028f, 0.0007f)
                curveToRelative(-0.0848f, 0.0064f, -0.5233f, 0.0325f, -1.5012f, 0.0325f)
                curveToRelative(-0.7778f, 0f, -1.33f, -0.0233f, -1.5237f, -0.0325f)
                curveToRelative(-3.0059f, -0.1322f, -5.2495f, -0.6555f, -5.2495f, -1.2819f)
                reflectiveCurveToRelative(2.2436f, -1.149f, 5.2495f, -1.2834f)
                verticalLineToRelative(2.0442f)
                curveToRelative(0.1965f, 0.0142f, 0.7594f, 0.0474f, 1.5372f, 0.0474f)
                curveToRelative(0.9334f, 0f, 1.4008f, -0.0389f, 1.4849f, -0.0466f)
                verticalLineTo(9.2356f)
                curveToRelative(2.9994f, 0.1337f, 5.2381f, 0.657f, 5.2381f, 1.282f)
                close()
                moveToRelative(5.19f, 0.5466f)
                lineTo(12.1248f, 22.389f)
                arcToRelative(0.1803f, 0.1803f, 0f, false, true, -0.2496f, 0f)
                lineTo(0.0562f, 11.0635f)
                arcToRelative(0.1781f, 0.1781f, 0f, false, true, -0.0382f, -0.2079f)
                lineToRelative(4.3762f, -9.1921f)
                arcToRelative(0.1767f, 0.1767f, 0f, false, true, 0.1626f, -0.1026f)
                horizontalLineToRelative(14.8878f)
                arcToRelative(0.1768f, 0.1768f, 0f, false, true, 0.1612f, 0.1032f)
                lineToRelative(4.3762f, 9.1922f)
                arcToRelative(0.1782f, 0.1782f, 0f, false, true, -0.0382f, 0.2079f)
                close()
                moveToRelative(-4.478f, -0.4038f)
                curveToRelative(0f, -0.8068f, -2.5515f, -1.4799f, -5.9473f, -1.6369f)
                verticalLineTo(7.195f)
                horizontalLineToRelative(4.186f)
                verticalLineTo(4.4055f)
                horizontalLineTo(6.3076f)
                verticalLineTo(7.195f)
                horizontalLineToRelative(4.1852f)
                verticalLineToRelative(1.8286f)
                curveToRelative(-3.4018f, 0.1562f, -5.9601f, 0.83f, -5.9601f, 1.6376f)
                curveToRelative(0f, 0.8075f, 2.5583f, 1.4806f, 5.9601f, 1.6376f)
                verticalLineToRelative(5.8618f)
                horizontalLineToRelative(3.025f)
                verticalLineToRelative(-5.8639f)
                curveToRelative(3.394f, -0.1563f, 5.948f, -0.8295f, 5.948f, -1.6363f)
                close()
            }
        }.build()
        return _Tether!!
    }

@Suppress("ObjectPropertyName")
private var _Tether: ImageVector? = null
