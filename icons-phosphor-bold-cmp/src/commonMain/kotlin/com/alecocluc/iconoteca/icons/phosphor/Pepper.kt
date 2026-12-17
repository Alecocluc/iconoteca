package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pepper: ImageVector
    get() {
        if (_Pepper != null) {
            return _Pepper!!
        }
        _Pepper = ImageVector.Builder(
            name = "Pepper",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170.56f, 36.82f)
                arcTo(44.08f, 44.08f, 0f, false, false, 128f, 4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(20f, 20f, 0f, false, true, 17.09f, 9.66f)
                arcTo(68.11f, 68.11f, 0f, false, false, 92f, 104f)
                curveToRelative(0f, 21.74f, -5.83f, 40.14f, -17.32f, 54.69f)
                curveToRelative(-12.22f, 15.47f, -31.18f, 27.08f, -56.34f, 34.49f)
                arcToRelative(20f, 20f, 0f, false, false, 2.2f, 38.91f)
                arcTo(268.22f, 268.22f, 0f, false, false, 66.64f, 236f)
                curveToRelative(41.61f, 0f, 88f, -9.38f, 120.21f, -36.38f)
                curveTo(214.16f, 176.72f, 228f, 144.55f, 228f, 104f)
                horizontalLineToRelative(0f)
                arcTo(68.11f, 68.11f, 0f, false, false, 170.56f, 36.82f)
                close()
                moveTo(160f, 60f)
                arcToRelative(44f, 44f, 0f, false, true, 40.32f, 26.41f)
                lineTo(192f, 90.58f)
                lineTo(165.37f, 77.26f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(128f, 90.58f)
                lineToRelative(-8.32f, -4.17f)
                arcTo(44f, 44f, 0f, false, true, 160f, 60f)
                close()
                moveToRelative(11.43f, 121.23f)
                curveToRelative(-17.4f, 14.59f, -42.33f, 24.47f, -72.1f, 28.58f)
                arcToRelative(251.28f, 251.28f, 0f, false, true, -58.21f, 0.89f)
                curveToRelative(46.68f, -18.51f, 72.28f, -52.54f, 74.68f, -99.39f)
                lineToRelative(6.83f, 3.42f)
                arcToRelative(12.07f, 12.07f, 0f, false, false, 10.74f, 0f)
                lineTo(160f, 101.41f)
                lineToRelative(26.63f, 13.32f)
                arcToRelative(12.07f, 12.07f, 0f, false, false, 10.74f, 0f)
                lineToRelative(6.43f, -3.22f)
                curveTo(202.24f, 141.07f, 191.38f, 164.5f, 171.43f, 181.23f)
                close()
            }
        }.build()
        return _Pepper!!
    }

@Suppress("ObjectPropertyName")
private var _Pepper: ImageVector? = null
