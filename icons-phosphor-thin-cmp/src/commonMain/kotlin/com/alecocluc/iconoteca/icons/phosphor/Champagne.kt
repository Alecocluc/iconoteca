package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Champagne: ImageVector
    get() {
        if (_Champagne != null) {
            return _Champagne!!
        }
        _Champagne = ImageVector.Builder(
            name = "Champagne",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(142.3f, 12f)
                horizontalLineTo(97.7f)
                arcToRelative(4f, 4f, 0f, false, false, -3.8f, 2.76f)
                curveToRelative(-1.45f, 4.47f, -35.2f, 109.75f, -6.13f, 149.78f)
                curveTo(94.5f, 173.79f, 104f, 178.92f, 116f, 179.83f)
                verticalLineTo(236f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(124f)
                verticalLineTo(179.83f)
                curveToRelative(12f, -0.91f, 21.5f, -6f, 28.22f, -15.29f)
                curveToRelative(29.08f, -40f, -4.67f, -145.31f, -6.12f, -149.78f)
                arcTo(4f, 4f, 0f, false, false, 142.3f, 12f)
                close()
                moveToRelative(-41.65f, 8f)
                horizontalLineToRelative(38.7f)
                arcTo(455.34f, 455.34f, 0f, false, true, 151f, 68f)
                horizontalLineTo(89f)
                arcTo(462f, 462f, 0f, false, true, 100.65f, 20f)
                close()
                moveToRelative(45.1f, 139.83f)
                curveTo(139.8f, 168f, 131.38f, 172f, 120f, 172f)
                reflectiveCurveToRelative(-19.8f, -4f, -25.75f, -12.16f)
                curveTo(81f, 141.63f, 82.6f, 106.72f, 87.6f, 76f)
                horizontalLineToRelative(64.81f)
                curveTo(158.86f, 116f, 156.57f, 144.94f, 145.75f, 159.83f)
                close()
                moveTo(228f, 52f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 228f, 52f)
                close()
                moveTo(204f, 20f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 204f, 20f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 204f, 100f)
                close()
            }
        }.build()
        return _Champagne!!
    }

@Suppress("ObjectPropertyName")
private var _Champagne: ImageVector? = null
