package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Spade: ImageVector
    get() {
        if (_Spade != null) {
            return _Spade!!
        }
        _Spade = ImageVector.Builder(
            name = "Spade",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(133.37f, 13.27f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                curveTo(118.44f, 15.36f, 20f, 65.4f, 20f, 136f)
                arcToRelative(60f, 60f, 0f, false, false, 69.51f, 59.25f)
                lineToRelative(-5.28f, 26.4f)
                arcTo(12f, 12f, 0f, false, false, 96f, 236f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 11.77f, -14.35f)
                lineToRelative(-5.28f, -26.4f)
                arcTo(60f, 60f, 0f, false, false, 236f, 136f)
                curveTo(236f, 65.4f, 137.56f, 15.36f, 133.37f, 13.27f)
                close()
                moveTo(176f, 172f)
                arcToRelative(35.88f, 35.88f, 0f, false, true, -19.09f, -5.47f)
                arcToRelative(12f, 12f, 0f, false, false, -18.14f, 12.52f)
                lineTo(145.36f, 212f)
                horizontalLineTo(110.64f)
                lineToRelative(6.59f, -32.95f)
                arcToRelative(12f, 12f, 0f, false, false, -18.14f, -12.52f)
                arcTo(36f, 36f, 0f, false, true, 44f, 136f)
                curveToRelative(0f, -28.29f, 23.57f, -53.95f, 43.34f, -70.49f)
                arcTo(274.68f, 274.68f, 0f, false, true, 128f, 37.63f)
                arcToRelative(274.16f, 274.16f, 0f, false, true, 40.66f, 27.88f)
                curveTo(188.43f, 82.05f, 212f, 107.71f, 212f, 136f)
                arcTo(36f, 36f, 0f, false, true, 176f, 172f)
                close()
            }
        }.build()
        return _Spade!!
    }

@Suppress("ObjectPropertyName")
private var _Spade: ImageVector? = null
