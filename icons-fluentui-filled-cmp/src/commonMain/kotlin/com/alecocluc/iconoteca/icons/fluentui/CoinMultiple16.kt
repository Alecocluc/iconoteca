package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CoinMultiple16: ImageVector
    get() {
        if (_CoinMultiple16 != null) {
            return _CoinMultiple16!!
        }
        _CoinMultiple16 = ImageVector.Builder(
            name = "CoinMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 4.5f)
                curveTo(13f, 6.43f, 10.76f, 8f, 8f, 8f)
                reflectiveCurveTo(3f, 6.43f, 3f, 4.5f)
                reflectiveCurveTo(5.24f, 1f, 8f, 1f)
                reflectiveCurveToRelative(5f, 1.57f, 5f, 3.5f)
                close()
                moveToRelative(-0.15f, 2.65f)
                arcTo(6.8f, 6.8f, 0f, false, true, 8f, 9f)
                curveToRelative(-2f, 0f, -3.76f, -0.73f, -4.85f, -1.85f)
                curveToRelative(-0.1f, 0.27f, -0.15f, 0.56f, -0.15f, 0.85f)
                curveToRelative(0f, 1.93f, 2.24f, 3.5f, 5f, 3.5f)
                reflectiveCurveToRelative(5f, -1.57f, 5f, -3.5f)
                curveToRelative(0f, -0.3f, -0.05f, -0.58f, -0.15f, -0.85f)
                close()
                moveToRelative(0f, 3.5f)
                arcTo(6.8f, 6.8f, 0f, false, true, 8f, 12.5f)
                curveToRelative(-2f, 0f, -3.76f, -0.73f, -4.85f, -1.85f)
                curveToRelative(-0.1f, 0.27f, -0.15f, 0.56f, -0.15f, 0.85f)
                curveTo(3f, 13.43f, 5.24f, 15f, 8f, 15f)
                reflectiveCurveToRelative(5f, -1.57f, 5f, -3.5f)
                curveToRelative(0f, -0.3f, -0.05f, -0.58f, -0.15f, -0.85f)
                close()
            }
        }.build()
        return _CoinMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple16: ImageVector? = null
