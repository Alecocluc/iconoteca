package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CoinMultiple32: ImageVector
    get() {
        if (_CoinMultiple32 != null) {
            return _CoinMultiple32!!
        }
        _CoinMultiple32 = ImageVector.Builder(
            name = "CoinMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.08f, 3.93f)
                arcTo(12.6f, 12.6f, 0f, false, true, 16f, 2f)
                curveToRelative(2.66f, 0f, 5.1f, 0.72f, 6.92f, 1.93f)
                curveTo(24.72f, 5.13f, 26f, 6.9f, 26f, 9f)
                reflectiveCurveToRelative(-1.27f, 3.87f, -3.08f, 5.07f)
                arcTo(12.6f, 12.6f, 0f, false, true, 16f, 16f)
                curveToRelative(-2.66f, 0f, -5.1f, -0.72f, -6.92f, -1.93f)
                curveTo(7.28f, 12.87f, 6f, 11.1f, 6f, 9f)
                reflectiveCurveToRelative(1.27f, -3.87f, 3.08f, -5.07f)
                close()
                moveToRelative(16.44f, 9.9f)
                arcToRelative(9.76f, 9.76f, 0f, false, true, -1.77f, 1.5f)
                arcTo(14.08f, 14.08f, 0f, false, true, 16f, 17.5f)
                curveToRelative(-2.91f, 0f, -5.66f, -0.78f, -7.75f, -2.18f)
                arcToRelative(9.75f, 9.75f, 0f, false, true, -1.77f, -1.5f)
                curveTo(6.18f, 14.5f, 6f, 15.22f, 6f, 16f)
                curveToRelative(0f, 2.1f, 1.27f, 3.87f, 3.08f, 5.07f)
                arcTo(12.6f, 12.6f, 0f, false, false, 16f, 23f)
                curveToRelative(2.66f, 0f, 5.1f, -0.72f, 6.92f, -1.93f)
                curveTo(24.72f, 19.87f, 26f, 18.1f, 26f, 16f)
                curveToRelative(0f, -0.77f, -0.17f, -1.5f, -0.48f, -2.18f)
                close()
                moveToRelative(0f, 7f)
                arcToRelative(9.76f, 9.76f, 0f, false, true, -1.77f, 1.5f)
                arcTo(14.08f, 14.08f, 0f, false, true, 16f, 24.5f)
                curveToRelative(-2.91f, 0f, -5.66f, -0.78f, -7.75f, -2.18f)
                arcToRelative(9.75f, 9.75f, 0f, false, true, -1.77f, -1.5f)
                curveTo(6.18f, 21.5f, 6f, 22.22f, 6f, 23f)
                curveToRelative(0f, 2.1f, 1.27f, 3.87f, 3.08f, 5.07f)
                arcTo(12.6f, 12.6f, 0f, false, false, 16f, 30f)
                curveToRelative(2.66f, 0f, 5.1f, -0.72f, 6.92f, -1.93f)
                curveTo(24.72f, 26.87f, 26f, 25.1f, 26f, 23f)
                curveToRelative(0f, -0.77f, -0.17f, -1.5f, -0.48f, -2.18f)
                close()
            }
        }.build()
        return _CoinMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple32: ImageVector? = null
