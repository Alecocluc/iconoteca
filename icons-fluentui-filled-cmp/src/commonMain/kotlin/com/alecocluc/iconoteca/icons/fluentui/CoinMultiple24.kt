package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CoinMultiple24: ImageVector
    get() {
        if (_CoinMultiple24 != null) {
            return _CoinMultiple24!!
        }
        _CoinMultiple24 = ImageVector.Builder(
            name = "CoinMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 7f)
                curveToRelative(0f, 2.76f, -3.13f, 5f, -7f, 5f)
                reflectiveCurveTo(5f, 9.76f, 5f, 7f)
                reflectiveCurveToRelative(3.13f, -5f, 7f, -5f)
                reflectiveCurveToRelative(7f, 2.24f, 7f, 5f)
                close()
                moveToRelative(-0.38f, 3.37f)
                curveTo(17.18f, 11.96f, 14.75f, 13f, 12f, 13f)
                reflectiveCurveToRelative(-5.18f, -1.04f, -6.62f, -2.63f)
                arcTo(3.73f, 3.73f, 0f, false, false, 5f, 12f)
                curveToRelative(0f, 2.76f, 3.13f, 5f, 7f, 5f)
                reflectiveCurveToRelative(7f, -2.24f, 7f, -5f)
                curveToRelative(0f, -0.57f, -0.13f, -1.12f, -0.38f, -1.63f)
                close()
                moveToRelative(0f, 5f)
                curveTo(17.18f, 16.96f, 14.75f, 18f, 12f, 18f)
                reflectiveCurveToRelative(-5.18f, -1.04f, -6.62f, -2.63f)
                arcTo(3.73f, 3.73f, 0f, false, false, 5f, 17f)
                curveToRelative(0f, 2.76f, 3.13f, 5f, 7f, 5f)
                reflectiveCurveToRelative(7f, -2.24f, 7f, -5f)
                curveToRelative(0f, -0.57f, -0.13f, -1.12f, -0.38f, -1.63f)
                close()
            }
        }.build()
        return _CoinMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple24: ImageVector? = null
