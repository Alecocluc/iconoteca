package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Carrot: ImageVector
    get() {
        if (_Carrot != null) {
            return _Carrot!!
        }
        _Carrot = ImageVector.Builder(
            name = "Carrot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 60f)
                horizontalLineTo(213f)
                lineToRelative(19.51f, -19.51f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, -17f)
                lineTo(196f, 43f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(50f)
                arcTo(68f, 68f, 0f, false, false, 96f, 63.87f)
                lineToRelative(0f, 0f)
                horizontalLineToRelative(0f)
                lineToRelative(0f, 0f)
                curveTo(55.45f, 103.68f, 25.18f, 197f, 21.78f, 207.77f)
                arcTo(20f, 20f, 0f, false, false, 40f, 236f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, 8.24f, -1.78f)
                curveToRelative(7.64f, -2.42f, 56.79f, -18.34f, 98.91f, -41.82f)
                lineToRelative(0.54f, -0.3f)
                curveToRelative(17.1f, -9.57f, 33f, -20.39f, 44.44f, -32f)
                arcTo(68f, 68f, 0f, false, false, 206f, 84f)
                horizontalLineToRelative(26f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-56.89f, 83.12f)
                lineToRelative(-0.09f, 0.09f)
                curveToRelative(-8.11f, 8.28f, -19.11f, 16.2f, -31.33f, 23.52f)
                lineToRelative(-23.21f, -23.21f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineToRelative(18.22f, 18.22f)
                curveToRelative(-30.29f, 15.17f, -62.13f, 26.42f, -75.26f, 30.82f)
                curveToRelative(6.77f, -20.22f, 29.79f, -84.8f, 58.34f, -119.74f)
                lineToRelative(30.7f, 30.7f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, -17f)
                lineTo(122.54f, 73.58f)
                arcToRelative(44f, 44f, 0f, false, true, 52.57f, 69.54f)
                close()
            }
        }.build()
        return _Carrot!!
    }

@Suppress("ObjectPropertyName")
private var _Carrot: ImageVector? = null
