package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Poo: ImageVector
    get() {
        if (_Poo != null) {
            return _Poo!!
        }
        _Poo = ImageVector.Builder(
            name = "Poo",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(268.9f, 0.9f)
                curveToRelative(-5.5f, -0.7f, -11f, 1.4f, -14.5f, 5.7f)
                reflectiveCurveToRelative(-4.6f, 10.1f, -2.8f, 15.4f)
                curveToRelative(2.8f, 8.2f, 4.3f, 16.9f, 4.3f, 26.1f)
                curveToRelative(0f, 44.1f, -35.7f, 79.9f, -79.8f, 80f)
                lineTo(160f, 128f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                curveToRelative(0f, 19.1f, 8.4f, 36.3f, 21.7f, 48f)
                lineTo(104f, 240f)
                curveToRelative(-39.8f, 0f, -72f, 32.2f, -72f, 72f)
                curveToRelative(0f, 23.2f, 11f, 43.8f, 28f, 57f)
                curveToRelative(-34.1f, 5.7f, -60f, 35.3f, -60f, 71f)
                curveToRelative(0f, 39.8f, 32.2f, 72f, 72f, 72f)
                lineToRelative(368f, 0f)
                curveToRelative(39.8f, 0f, 72f, -32.2f, 72f, -72f)
                curveToRelative(0f, -35.7f, -25.9f, -65.3f, -60f, -71f)
                curveToRelative(17f, -13.2f, 28f, -33.8f, 28f, -57f)
                curveToRelative(0f, -39.8f, -32.2f, -72f, -72f, -72f)
                lineToRelative(-13.7f, 0f)
                curveToRelative(13.3f, -11.7f, 21.7f, -28.9f, 21.7f, -48f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-5.5f, 0f)
                curveToRelative(3.5f, -10f, 5.5f, -20.8f, 5.5f, -32f)
                curveToRelative(0f, -48.6f, -36.2f, -88.8f, -83.1f, -95.1f)
                close()
                moveTo(192f, 256f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(96f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(64f, 108.3f)
                curveToRelative(0f, 2.4f, -0.7f, 4.8f, -2.2f, 6.7f)
                curveToRelative(-8.2f, 10.5f, -39.5f, 45f, -93.8f, 45f)
                reflectiveCurveToRelative(-85.6f, -34.6f, -93.8f, -45f)
                curveToRelative(-1.5f, -1.9f, -2.2f, -4.3f, -2.2f, -6.7f)
                curveToRelative(0f, -6.8f, 5.5f, -12.3f, 12.3f, -12.3f)
                lineToRelative(167.4f, 0f)
                curveToRelative(6.8f, 0f, 12.3f, 5.5f, 12.3f, 12.3f)
                close()
            }
        }.build()
        return _Poo!!
    }

@Suppress("ObjectPropertyName")
private var _Poo: ImageVector? = null
