package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TestTube: ImageVector
    get() {
        if (_TestTube != null) {
            return _TestTube!!
        }
        _TestTube = ImageVector.Builder(
            name = "TestTube",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.83f, 89.18f)
                lineToRelative(-60f, -60f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineTo(39.94f, 158.41f)
                arcTo(40.78f, 40.78f, 0f, false, false, 97.6f, 216.08f)
                lineTo(210.16f, 103.5f)
                lineToRelative(23.1f, -7.7f)
                arcToRelative(4f, 4f, 0f, false, false, 1.57f, -6.62f)
                close()
                moveTo(91.94f, 210.42f)
                arcTo(32.77f, 32.77f, 0f, true, true, 45.6f, 164.07f)
                lineTo(75f, 134.63f)
                curveToRelative(9.2f, -3.38f, 23.94f, -5.08f, 43.11f, 4.93f)
                curveToRelative(12.09f, 6.31f, 22.74f, 8.48f, 31.66f, 8.48f)
                curveToRelative(1.64f, 0f, 3.2f, -0.09f, 4.73f, -0.22f)
                close()
                moveTo(206.74f, 96.21f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, -1.57f, 1f)
                lineTo(165f, 137.39f)
                curveToRelative(-9.2f, 3.38f, -23.94f, 5.08f, -43.11f, -4.93f)
                curveToRelative(-14.3f, -7.47f, -26.58f, -9.13f, -36.38f, -8.27f)
                lineTo(172f, 37.66f)
                lineToRelative(52.6f, 52.6f)
                close()
            }
        }.build()
        return _TestTube!!
    }

@Suppress("ObjectPropertyName")
private var _TestTube: ImageVector? = null
