package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PersonSimpleThrow: ImageVector
    get() {
        if (_PersonSimpleThrow != null) {
            return _PersonSimpleThrow!!
        }
        _PersonSimpleThrow = ImageVector.Builder(
            name = "PersonSimpleThrow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 92f)
                arcTo(36f, 36f, 0f, true, false, 92f, 56f)
                arcTo(36f, 36f, 0f, false, false, 128f, 92f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 44f)
                close()
                moveTo(44f, 96f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 44f, 96f)
                close()
                moveToRelative(184f, 17.6f)
                arcTo(12f, 12f, 0f, false, true, 208.49f, 123f)
                reflectiveCurveToRelative(-21f, -15.48f, -53.34f, 0.28f)
                curveToRelative(-0.34f, 4.75f, -1f, 10.94f, -2.13f, 18f)
                lineToRelative(30.66f, 25.55f)
                arcToRelative(12f, 12f, 0f, false, true, 3.7f, 13f)
                lineToRelative(-16f, 48f)
                arcToRelative(12f, 12f, 0f, true, true, -22.76f, -7.59f)
                lineTo(162f, 180f)
                lineToRelative(-15.44f, -12.86f)
                arcToRelative(136.39f, 136.39f, 0f, false, true, -5.72f, 14.23f)
                curveToRelative(-14.64f, 31f, -39.34f, 51.93f, -73.42f, 62.15f)
                arcTo(11.82f, 11.82f, 0f, false, true, 64f, 244f)
                arcToRelative(12f, 12f, 0f, false, true, -3.45f, -23.5f)
                curveToRelative(37.84f, -11.35f, 60.77f, -38.71f, 68.41f, -81.44f)
                curveToRelative(-24f, 13.54f, -43.11f, 17f, -56.46f, 17f)
                arcTo(65.87f, 65.87f, 0f, false, true, 51f, 152.31f)
                arcToRelative(12f, 12f, 0f, false, true, 9.72f, -21.93f)
                curveToRelative(0.43f, 0.17f, 25.42f, 9.53f, 68.5f, -19.76f)
                curveToRelative(54.71f, -37.18f, 94.26f, -6.38f, 94.26f, -6.38f)
                arcTo(12f, 12f, 0f, false, true, 228f, 113.6f)
                close()
            }
        }.build()
        return _PersonSimpleThrow!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleThrow: ImageVector? = null
