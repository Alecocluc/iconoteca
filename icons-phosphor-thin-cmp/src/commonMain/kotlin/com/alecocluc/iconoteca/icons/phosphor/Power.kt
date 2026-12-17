package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Power: ImageVector
    get() {
        if (_Power != null) {
            return _Power!!
        }
        _Power = ImageVector.Builder(
            name = "Power",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(124f, 128f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(54.18f, -75.35f)
                arcToRelative(4f, 4f, 0f, true, false, -4.36f, 6.7f)
                curveTo(198.08f, 75.17f, 212f, 100.2f, 212f, 128f)
                arcToRelative(84f, 84f, 0f, false, true, -168f, 0f)
                curveToRelative(0f, -27.8f, 13.92f, -52.83f, 38.18f, -68.65f)
                arcToRelative(4f, 4f, 0f, false, false, -4.36f, -6.7f)
                curveTo(51.24f, 70f, 36f, 97.44f, 36f, 128f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                curveTo(220f, 97.44f, 204.76f, 70f, 178.18f, 52.65f)
                close()
            }
        }.build()
        return _Power!!
    }

@Suppress("ObjectPropertyName")
private var _Power: ImageVector? = null
