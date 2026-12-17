package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CoinMultiple20: ImageVector
    get() {
        if (_CoinMultiple20 != null) {
            return _CoinMultiple20!!
        }
        _CoinMultiple20 = ImageVector.Builder(
            name = "CoinMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 6f)
                curveToRelative(0f, 2.2f, -2.69f, 4f, -6f, 4f)
                reflectiveCurveTo(4f, 8.2f, 4f, 6f)
                reflectiveCurveToRelative(2.69f, -4f, 6f, -4f)
                reflectiveCurveToRelative(6f, 1.8f, 6f, 4f)
                close()
                moveToRelative(-0.25f, 2.85f)
                curveTo(14.49f, 10.15f, 12.38f, 11f, 10f, 11f)
                reflectiveCurveToRelative(-4.49f, -0.85f, -5.75f, -2.15f)
                curveTo(4.09f, 9.22f, 4f, 9.6f, 4f, 10f)
                curveToRelative(0f, 2.2f, 2.69f, 4f, 6f, 4f)
                reflectiveCurveToRelative(6f, -1.8f, 6f, -4f)
                curveToRelative(0f, -0.4f, -0.09f, -0.78f, -0.25f, -1.15f)
                close()
                moveToRelative(0f, 4f)
                curveTo(14.49f, 14.15f, 12.38f, 15f, 10f, 15f)
                reflectiveCurveToRelative(-4.49f, -0.85f, -5.75f, -2.15f)
                curveTo(4.09f, 13.22f, 4f, 13.6f, 4f, 14f)
                curveToRelative(0f, 2.2f, 2.69f, 4f, 6f, 4f)
                reflectiveCurveToRelative(6f, -1.8f, 6f, -4f)
                curveToRelative(0f, -0.4f, -0.09f, -0.78f, -0.25f, -1.15f)
                close()
            }
        }.build()
        return _CoinMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple20: ImageVector? = null
