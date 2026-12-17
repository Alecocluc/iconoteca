package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Knife: ImageVector
    get() {
        if (_Knife != null) {
            return _Knife!!
        }
        _Knife = ImageVector.Builder(
            name = "Knife",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229f, 35f)
                arcToRelative(24f, 24f, 0f, false, false, -34f, 0f)
                lineTo(21.14f, 213.4f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, 6.7f)
                arcToRelative(150.65f, 150.65f, 0f, false, false, 34f, 3.9f)
                curveToRelative(32.64f, 0f, 65.34f, -10.65f, 96.12f, -31.52f)
                curveToRelative(31.2f, -21.15f, 49.21f, -45f, 50f, -46f)
                arcToRelative(4f, 4f, 0f, false, false, -0.37f, -5.24f)
                lineToRelative(-21.48f, -21.5f)
                lineTo(229f, 69f)
                arcTo(24.09f, 24.09f, 0f, false, false, 229f, 35f)
                close()
                moveTo(194.65f, 144.41f)
                arcToRelative(226.48f, 226.48f, 0f, false, true, -45.89f, 41.44f)
                curveTo(110.83f, 211.57f, 71.58f, 220.94f, 32f, 213.75f)
                lineTo(146.53f, 96.24f)
                close()
                moveToRelative(28.68f, -81.07f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -0.09f, 0.09f)
                lineTo(175.7f, 114.11f)
                lineToRelative(-23.58f, -23.6f)
                lineToRelative(48.57f, -49.83f)
                arcToRelative(16f, 16f, 0f, false, true, 22.64f, 22.66f)
                close()
            }
        }.build()
        return _Knife!!
    }

@Suppress("ObjectPropertyName")
private var _Knife: ImageVector? = null
