package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Scrapy: ImageVector
    get() {
        if (_Scrapy != null) {
            return _Scrapy!!
        }
        _Scrapy = ImageVector.Builder(
            name = "Scrapy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                curveToRelative(0f, 6.628f, 5.373f, 12f, 12f, 12f)
                curveToRelative(6.628f, 0f, 12f, -5.372f, 12f, -12f)
                curveToRelative(0f, -6.627f, -5.372f, -12f, -12f, -12f)
                close()
                moveToRelative(0f, 1.113f)
                curveToRelative(6.003f, 0f, 10.887f, 4.884f, 10.887f, 10.887f)
                reflectiveCurveTo(18.003f, 22.887f, 12f, 22.887f)
                reflectiveCurveTo(1.113f, 18.003f, 1.113f, 12f)
                reflectiveCurveTo(5.997f, 1.113f, 12f, 1.113f)
                close()
                moveToRelative(7.03f, 5.201f)
                curveToRelative(-0.536f, -0.002f, -1.28f, 0.304f, -2.255f, 1.098f)
                curveToRelative(-1.052f, 0.858f, -3.814f, 3.045f, -3.814f, 3.045f)
                lineToRelative(1.025f, 1.3f)
                curveToRelative(4.694f, -2.558f, 6.19f, -3.167f, 6.116f, -4.294f)
                curveToRelative(-0.042f, -0.634f, -0.384f, -1.146f, -1.073f, -1.149f)
                close()
                moveToRelative(-0.507f, 0.752f)
                curveToRelative(0.147f, 0f, 0.266f, 0.106f, 0.266f, 0.239f)
                curveToRelative(0f, 0.132f, -0.119f, 0.238f, -0.266f, 0.238f)
                curveToRelative(-0.146f, 0f, -0.265f, -0.106f, -0.265f, -0.238f)
                curveToRelative(0f, -0.171f, 0.162f, -0.239f, 0.265f, -0.239f)
                close()
                moveToRelative(-1.58f, 1.489f)
                curveToRelative(0f, 0.131f, -0.118f, 0.238f, -0.265f, 0.238f)
                curveToRelative(-0.147f, 0f, -0.264f, -0.107f, -0.264f, -0.238f)
                curveToRelative(0f, -0.128f, 0.11f, -0.234f, 0.24f, -0.24f)
                curveToRelative(0.13f, -0.006f, 0.29f, 0.077f, 0.29f, 0.24f)
                close()
                moveToRelative(-2.109f, 1.01f)
                curveToRelative(0.147f, 0f, 0.266f, 0.106f, 0.266f, 0.238f)
                reflectiveCurveToRelative(-0.12f, 0.238f, -0.266f, 0.238f)
                curveToRelative(-0.146f, 0f, -0.266f, -0.106f, -0.266f, -0.238f)
                curveToRelative(0f, -0.148f, 0.139f, -0.239f, 0.266f, -0.239f)
                close()
                moveToRelative(-2.445f, 0.972f)
                curveToRelative(-1.502f, 0.225f, -5.807f, 0.992f, -8.01f, 2.672f)
                lineToRelative(3.574f, 5.387f)
                reflectiveCurveToRelative(4.706f, -2.932f, 5.863f, -6.244f)
                close()
            }
        }.build()
        return _Scrapy!!
    }

@Suppress("ObjectPropertyName")
private var _Scrapy: ImageVector? = null
