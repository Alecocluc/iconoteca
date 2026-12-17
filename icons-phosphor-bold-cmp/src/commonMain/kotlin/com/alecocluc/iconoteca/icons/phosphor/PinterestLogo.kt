package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PinterestLogo: ImageVector
    get() {
        if (_PinterestLogo != null) {
            return _PinterestLogo!!
        }
        _PinterestLogo = ImageVector.Builder(
            name = "PinterestLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 112f)
                curveToRelative(0f, 23.6f, -8.29f, 45.23f, -23.35f, 60.88f)
                curveTo(182.52f, 187.57f, 163.33f, 196f, 144f, 196f)
                curveToRelative(-15.45f, 0f, -26.78f, -4.18f, -34.89f, -9.31f)
                lineToRelative(-9.43f, 40.06f)
                arcToRelative(12f, 12f, 0f, true, true, -23.36f, -5.5f)
                lineToRelative(32f, -136f)
                arcToRelative(12f, 12f, 0f, true, true, 23.36f, 5.5f)
                lineToRelative(-16.45f, 69.93f)
                curveTo(118.72f, 164.86f, 127.16f, 172f, 144f, 172f)
                curveToRelative(25.56f, 0f, 52f, -22.45f, 52f, -60f)
                arcTo(68f, 68f, 0f, true, false, 69.09f, 146f)
                arcToRelative(12f, 12f, 0f, false, true, -20.77f, 12f)
                arcTo(92f, 92f, 0f, true, true, 220f, 112f)
                close()
            }
        }.build()
        return _PinterestLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PinterestLogo: ImageVector? = null
