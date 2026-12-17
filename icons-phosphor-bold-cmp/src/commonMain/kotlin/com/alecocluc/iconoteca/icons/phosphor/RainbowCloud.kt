package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.RainbowCloud: ImageVector
    get() {
        if (_RainbowCloud != null) {
            return _RainbowCloud!!
        }
        _RainbowCloud = ImageVector.Builder(
            name = "RainbowCloud",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 108f)
                arcToRelative(52.23f, 52.23f, 0f, false, false, -47.23f, 30.23f)
                horizontalLineTo(156f)
                curveToRelative(-19.85f, 0f, -36f, 16.55f, -36f, 36.89f)
                reflectiveCurveTo(136.15f, 212f, 156f, 212f)
                horizontalLineToRelative(48f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, -104f)
                close()
                moveToRelative(0f, 80f)
                horizontalLineTo(156f)
                curveToRelative(-6.62f, 0f, -12f, -5.78f, -12f, -12.89f)
                reflectiveCurveToRelative(5.38f, -12.89f, 12f, -12.89f)
                arcToRelative(11f, 11f, 0f, false, true, 4.26f, 0.84f)
                arcToRelative(12f, 12f, 0f, false, false, 16.31f, -8.71f)
                arcTo(28f, 28f, 0f, true, true, 204f, 188f)
                close()
                moveToRelative(-94.78f, -51.16f)
                arcToRelative(12f, 12f, 0f, false, true, -2.12f, 16.83f)
                arcTo(8f, 8f, 0f, false, false, 104f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(160f)
                arcToRelative(31.8f, 31.8f, 0f, false, true, 12.38f, -25.28f)
                arcTo(12f, 12f, 0f, false, true, 109.22f, 136.84f)
                close()
                moveToRelative(27.44f, -18f)
                arcTo(48f, 48f, 0f, false, false, 64f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(160f)
                arcTo(72f, 72f, 0f, false, true, 149f, 98.23f)
                arcToRelative(12f, 12f, 0f, false, true, -12.35f, 20.58f)
                close()
                moveTo(24f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(160f)
                arcTo(112f, 112f, 0f, false, true, 185.47f, 75.46f)
                arcToRelative(12f, 12f, 0f, false, true, -15.75f, 18.11f)
                arcTo(88f, 88f, 0f, false, false, 24f, 160f)
                close()
            }
        }.build()
        return _RainbowCloud!!
    }

@Suppress("ObjectPropertyName")
private var _RainbowCloud: ImageVector? = null
