package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Smiley: ImageVector
    get() {
        if (_Smiley != null) {
            return _Smiley!!
        }
        _Smiley = ImageVector.Builder(
            name = "Smiley",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171.46f, 154f)
                curveToRelative(-9.55f, 16.52f, -25.39f, 26f, -43.46f, 26f)
                reflectiveCurveToRelative(-33.91f, -9.48f, -43.46f, -26f)
                arcToRelative(4f, 4f, 0f, false, true, 6.92f, -4f)
                curveToRelative(8.21f, 14.19f, 21.19f, 22f, 36.54f, 22f)
                reflectiveCurveToRelative(28.33f, -7.81f, 36.54f, -22f)
                arcToRelative(4f, 4f, 0f, true, true, 6.92f, 4f)
                close()
                moveTo(228f, 128f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(92f, 92f, 0f, true, false, -92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, false, 220f, 128f)
                close()
                moveTo(92f, 116f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 92f, 116f)
                close()
                moveToRelative(72f, -16f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 164f, 100f)
                close()
            }
        }.build()
        return _Smiley!!
    }

@Suppress("ObjectPropertyName")
private var _Smiley: ImageVector? = null
