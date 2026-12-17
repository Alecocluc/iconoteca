package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Prometheus: ImageVector
    get() {
        if (_Prometheus != null) {
            return _Prometheus!!
        }
        _Prometheus = ImageVector.Builder(
            name = "Prometheus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.372f, 0f, 12f)
                curveToRelative(0f, 6.627f, 5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                curveToRelative(0f, -6.628f, -5.373f, -12f, -12f, -12f)
                close()
                moveToRelative(0f, 22.46f)
                curveToRelative(-1.885f, 0f, -3.414f, -1.26f, -3.414f, -2.814f)
                horizontalLineToRelative(6.828f)
                curveToRelative(0f, 1.553f, -1.528f, 2.813f, -3.414f, 2.813f)
                close()
                moveToRelative(5.64f, -3.745f)
                horizontalLineTo(6.36f)
                verticalLineToRelative(-2.046f)
                horizontalLineToRelative(11.28f)
                verticalLineToRelative(2.046f)
                close()
                moveToRelative(-0.04f, -3.098f)
                horizontalLineTo(6.391f)
                curveToRelative(-0.037f, -0.043f, -0.075f, -0.086f, -0.111f, -0.13f)
                curveToRelative(-1.155f, -1.401f, -1.427f, -2.133f, -1.69f, -2.879f)
                curveToRelative(-0.005f, -0.025f, 1.4f, 0.287f, 2.395f, 0.511f)
                curveToRelative(0f, 0f, 0.513f, 0.119f, 1.262f, 0.255f)
                curveToRelative(-0.72f, -0.843f, -1.147f, -1.915f, -1.147f, -3.01f)
                curveToRelative(0f, -2.406f, 1.845f, -4.508f, 1.18f, -6.207f)
                curveToRelative(0.648f, 0.053f, 1.34f, 1.367f, 1.387f, 3.422f)
                curveToRelative(0.689f, -0.951f, 0.977f, -2.69f, 0.977f, -3.755f)
                curveToRelative(0f, -1.103f, 0.727f, -2.385f, 1.454f, -2.429f)
                curveToRelative(-0.648f, 1.069f, 0.168f, 1.984f, 0.894f, 4.256f)
                curveToRelative(0.272f, 0.854f, 0.237f, 2.29f, 0.447f, 3.201f)
                curveToRelative(0.07f, -1.892f, 0.395f, -4.652f, 1.595f, -5.605f)
                curveToRelative(-0.529f, 1.2f, 0.079f, 2.702f, 0.494f, 3.424f)
                curveToRelative(0.671f, 1.164f, 1.078f, 2.047f, 1.078f, 3.716f)
                arcToRelative(4.642f, 4.642f, 0f, false, true, -1.11f, 2.996f)
                curveToRelative(0.792f, -0.149f, 1.34f, -0.283f, 1.34f, -0.283f)
                lineToRelative(2.573f, -0.502f)
                reflectiveCurveToRelative(-0.374f, 1.538f, -1.81f, 3.019f)
                close()
            }
        }.build()
        return _Prometheus!!
    }

@Suppress("ObjectPropertyName")
private var _Prometheus: ImageVector? = null
