package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PersonSimpleThrow: ImageVector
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
                moveTo(128f, 84f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 36f)
                close()
                moveTo(52f, 96f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 52f, 96f)
                close()
                moveToRelative(167.12f, 12.1f)
                arcToRelative(4f, 4f, 0f, false, true, -5.62f, 0.62f)
                curveToRelative(-1.2f, -0.94f, -26.41f, -20.11f, -65.7f, 1.3f)
                curveToRelative(0f, 0.28f, 0f, 0.54f, 0f, 0.84f)
                arcToRelative(210.61f, 210.61f, 0f, false, true, -3.43f, 33.54f)
                lineToRelative(34.23f, 28.53f)
                arcToRelative(4f, 4f, 0f, false, true, 1.23f, 4.33f)
                lineToRelative(-16f, 48f)
                arcTo(4f, 4f, 0f, false, true, 160f, 228f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, -1.26f, -0.21f)
                arcToRelative(4f, 4f, 0f, false, true, -2.53f, -5.06f)
                lineToRelative(15.13f, -45.41f)
                lineToRelative(-29f, -24.13f)
                arcTo(138.23f, 138.23f, 0f, false, true, 135.81f, 173f)
                curveToRelative(-13.26f, 31.58f, -37f, 52.71f, -70.66f, 62.8f)
                arcTo(3.82f, 3.82f, 0f, false, true, 64f, 236f)
                arcToRelative(4f, 4f, 0f, false, true, -1.15f, -7.83f)
                curveToRelative(69.32f, -20.8f, 75.54f, -86.09f, 76.74f, -113.21f)
                lineToRelative(-1.34f, 0.9f)
                curveTo(109.24f, 135.58f, 86.78f, 140f, 72.42f, 140f)
                curveToRelative(-11.24f, 0f, -17.51f, -2.73f, -18.08f, -3f)
                arcToRelative(4f, 4f, 0f, true, true, 3.32f, -7.28f)
                curveToRelative(0.25f, 0.11f, 28.44f, 11.87f, 76.09f, -20.52f)
                curveToRelative(25.89f, -17.6f, 47.41f, -18.6f, 60.91f, -16.34f)
                curveToRelative(14.86f, 2.48f, 23.48f, 9.29f, 23.84f, 9.58f)
                arcTo(4f, 4f, 0f, false, true, 219.12f, 108.1f)
                close()
            }
        }.build()
        return _PersonSimpleThrow!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleThrow: ImageVector? = null
