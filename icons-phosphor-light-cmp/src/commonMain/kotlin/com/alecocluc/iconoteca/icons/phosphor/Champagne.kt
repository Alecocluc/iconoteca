package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Champagne: ImageVector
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
                moveTo(142.26f, 10f)
                horizontalLineTo(97.65f)
                arcTo(6f, 6f, 0f, false, false, 92f, 14.14f)
                curveToRelative(-1.47f, 4.51f, -35.53f, 110.73f, -5.85f, 151.57f)
                curveToRelative(6.75f, 9.28f, 16.1f, 14.62f, 27.86f, 15.95f)
                verticalLineTo(234f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                horizontalLineTo(126f)
                verticalLineTo(181.66f)
                curveToRelative(11.76f, -1.33f, 21.11f, -6.67f, 27.85f, -15.95f)
                curveToRelative(29.68f, -40.84f, -4.37f, -147.06f, -5.84f, -151.57f)
                arcTo(6f, 6f, 0f, false, false, 142.26f, 10f)
                close()
                moveTo(102.08f, 22f)
                horizontalLineToRelative(35.75f)
                curveToRelative(2.24f, 7.48f, 7f, 24.29f, 10.75f, 44f)
                horizontalLineTo(91.34f)
                curveTo(95.09f, 46.29f, 99.85f, 29.48f, 102.08f, 22f)
                close()
                moveToRelative(42f, 136.66f)
                curveTo(138.55f, 166.29f, 130.66f, 170f, 120f, 170f)
                reflectiveCurveToRelative(-18.6f, -3.71f, -24.14f, -11.34f)
                curveTo(85.46f, 144.42f, 83.21f, 116.55f, 89.25f, 78f)
                horizontalLineToRelative(61.42f)
                curveTo(156.71f, 116.55f, 154.45f, 144.42f, 144.1f, 158.66f)
                close()
                moveTo(230f, 52f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 230f, 52f)
                close()
                moveTo(206f, 20f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 206f, 20f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 206f, 100f)
                close()
            }
        }.build()
        return _Champagne!!
    }

@Suppress("ObjectPropertyName")
private var _Champagne: ImageVector? = null
