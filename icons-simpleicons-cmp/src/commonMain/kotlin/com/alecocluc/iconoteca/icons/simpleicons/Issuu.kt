package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Issuu: ImageVector
    get() {
        if (_Issuu != null) {
            return _Issuu!!
        }
        _Issuu = ImageVector.Builder(
            name = "Issuu",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.996f, 0f)
                arcTo(0.998f, 0.998f, 0f, false, false, 0f, 0.996f)
                verticalLineTo(12f)
                curveToRelative(0f, 6.628f, 5.372f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.372f, 12f, -12f)
                reflectiveCurveTo(18.628f, 0f, 12f, 0f)
                horizontalLineTo(0.996f)
                close()
                moveToRelative(11.17f, 3.582f)
                arcToRelative(8.333f, 8.333f, 0f, false, true, 8.254f, 8.41f)
                arcToRelative(8.333f, 8.333f, 0f, false, true, -8.41f, 8.252f)
                curveToRelative(-4.597f, -0.045f, -8.296f, -3.81f, -8.254f, -8.41f)
                curveToRelative(0.045f, -4.6f, 3.81f, -8.296f, 8.41f, -8.252f)
                close()
                moveToRelative(-0.031f, 2.27f)
                arcToRelative(6.107f, 6.107f, 0f, false, false, -6.155f, 6.046f)
                arcToRelative(6.109f, 6.109f, 0f, false, false, 6.05f, 6.163f)
                arcToRelative(6.099f, 6.099f, 0f, false, false, 6.154f, -6.047f)
                arcToRelative(6.107f, 6.107f, 0f, false, false, -6.041f, -6.162f)
                horizontalLineToRelative(-0.008f)
                close()
                moveToRelative(-0.02f, 3.013f)
                arcToRelative(3.098f, 3.098f, 0f, false, true, 3.063f, 3.123f)
                arcToRelative(3.088f, 3.088f, 0f, false, true, -3.121f, 3.06f)
                lineToRelative(0.002f, -0.001f)
                arcToRelative(3.091f, 3.091f, 0f, false, true, 0.056f, -6.182f)
                close()
            }
        }.build()
        return _Issuu!!
    }

@Suppress("ObjectPropertyName")
private var _Issuu: ImageVector? = null
