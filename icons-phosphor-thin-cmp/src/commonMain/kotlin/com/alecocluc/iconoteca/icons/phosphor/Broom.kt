package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Broom: ImageVector
    get() {
        if (_Broom != null) {
            return _Broom!!
        }
        _Broom = ImageVector.Builder(
            name = "Broom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233.75f, 220.4f)
                curveTo(209.76f, 208.75f, 196f, 183.82f, 196f, 152f)
                verticalLineTo(134.72f)
                arcToRelative(12f, 12f, 0f, false, false, -7.56f, -11.15f)
                lineToRelative(-24.89f, -9.83f)
                arcToRelative(12f, 12f, 0f, false, true, -6.71f, -15.55f)
                lineToRelative(21.33f, -53f)
                arcToRelative(23.88f, 23.88f, 0f, false, false, -31.93f, -31f)
                arcTo(24.72f, 24.72f, 0f, false, false, 133.62f, 27.3f)
                lineToRelative(-21f, 53.1f)
                arcTo(12f, 12f, 0f, false, true, 97f, 87.13f)
                lineTo(71.63f, 76.84f)
                arcToRelative(12f, 12f, 0f, false, false, -13f, 2.73f)
                curveTo(38.3f, 100.45f, 28f, 124.82f, 28f, 152f)
                arcToRelative(107.5f, 107.5f, 0f, false, false, 30.07f, 74.77f)
                arcTo(4f, 4f, 0f, false, false, 61f, 228f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 1.75f, -7.6f)
                close()
                moveTo(64.34f, 85.15f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 4.3f, -0.89f)
                lineTo(94f, 94.55f)
                arcToRelative(20f, 20f, 0f, false, false, 26f, -11.2f)
                lineToRelative(21f, -53f)
                curveTo(144.39f, 22.19f, 153.61f, 18f, 161.58f, 21f)
                arcToRelative(16f, 16f, 0f, false, true, 9.19f, 21.16f)
                lineTo(149.41f, 95.22f)
                arcToRelative(20f, 20f, 0f, false, false, 11.18f, 26f)
                lineToRelative(24.9f, 9.83f)
                arcToRelative(4f, 4f, 0f, false, true, 2.51f, 3.72f)
                verticalLineTo(152f)
                curveToRelative(0f, 2.36f, 0.08f, 4.69f, 0.22f, 7f)
                lineToRelative(-138.5f, -55.4f)
                arcTo(110.84f, 110.84f, 0f, false, true, 64.34f, 85.15f)
                close()
                moveTo(113.56f, 220f)
                arcTo(91.35f, 91.35f, 0f, false, true, 86.9f, 175f)
                arcToRelative(4f, 4f, 0f, false, false, -7.75f, 2f)
                arcToRelative(100.21f, 100.21f, 0f, false, false, 23.09f, 43f)
                horizontalLineTo(62.68f)
                arcTo(99.5f, 99.5f, 0f, false, true, 36f, 152f)
                arcToRelative(89.37f, 89.37f, 0f, false, true, 9.73f, -41.4f)
                lineTo(189.13f, 168f)
                curveToRelative(3.22f, 22f, 13.23f, 40.09f, 28.8f, 52f)
                close()
            }
        }.build()
        return _Broom!!
    }

@Suppress("ObjectPropertyName")
private var _Broom: ImageVector? = null
