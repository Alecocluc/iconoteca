package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Parachute: ImageVector
    get() {
        if (_Parachute != null) {
            return _Parachute!!
        }
        _Parachute = ImageVector.Builder(
            name = "Parachute",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 24f)
                reflectiveCurveTo(88f, 48f, 88f, 120f)
                horizontalLineTo(32f)
                arcTo(96f, 96f, 0f, false, true, 128f, 24f)
                close()
                moveToRelative(0f, 0f)
                reflectiveCurveToRelative(40f, 24f, 40f, 96f)
                horizontalLineToRelative(56f)
                arcTo(96f, 96f, 0f, false, false, 128f, 24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 120f)
                arcTo(104.12f, 104.12f, 0f, false, false, 128f, 16f)
                horizontalLineToRelative(0f)
                arcTo(104.12f, 104.12f, 0f, false, false, 24f, 120f)
                arcToRelative(8f, 8f, 0f, false, false, 3.12f, 6.33f)
                lineToRelative(0.08f, 0.07f)
                lineTo(120f, 196f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineToRelative(-8f)
                verticalLineTo(196f)
                lineToRelative(92.8f, -69.6f)
                horizontalLineToRelative(0f)
                arcTo(8f, 8f, 0f, false, false, 232f, 120f)
                close()
                moveToRelative(-16.36f, -8f)
                horizontalLineTo(175.83f)
                curveToRelative(-1.54f, -37.95f, -13.91f, -62.43f, -25.11f, -77f)
                arcTo(88.2f, 88.2f, 0f, false, true, 215.64f, 112f)
                close()
                moveTo(128f, 34f)
                arcToRelative(76.89f, 76.89f, 0f, false, true, 13.88f, 16.22f)
                curveTo(149.49f, 62f, 158.45f, 81.87f, 159.82f, 112f)
                horizontalLineTo(96.18f)
                curveToRelative(1.37f, -30.13f, 10.33f, -50f, 17.94f, -61.74f)
                arcTo(76.92f, 76.92f, 0f, false, true, 128f, 34f)
                close()
                moveToRelative(26.4f, 94f)
                lineTo(128f, 175.53f)
                lineTo(101.6f, 128f)
                close()
                moveToRelative(-71.11f, 0f)
                lineToRelative(19.5f, 35.09f)
                lineTo(56f, 128f)
                close()
                moveToRelative(89.42f, 0f)
                horizontalLineTo(200f)
                lineToRelative(-46.79f, 35.09f)
                close()
                moveTo(105.28f, 35f)
                curveToRelative(-11.2f, 14.57f, -23.57f, 39.05f, -25.11f, 77f)
                horizontalLineTo(40.36f)
                arcTo(88.2f, 88.2f, 0f, false, true, 105.28f, 35f)
                close()
            }
        }.build()
        return _Parachute!!
    }

@Suppress("ObjectPropertyName")
private var _Parachute: ImageVector? = null
