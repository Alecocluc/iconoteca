package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SmileyAngry: ImageVector
    get() {
        if (_SmileyAngry != null) {
            return _SmileyAngry!!
        }
        _SmileyAngry = ImageVector.Builder(
            name = "SmileyAngry",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 140f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 100f, 140f)
                close()
                moveToRelative(64f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 164f, 132f)
                close()
                moveToRelative(64f, -4f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(92f, 92f, 0f, true, false, -92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, false, 220f, 128f)
                close()
                moveTo(173.78f, 84.67f)
                lineTo(128f, 115.19f)
                lineTo(82.22f, 84.67f)
                arcToRelative(4f, 4f, 0f, true, false, -4.44f, 6.66f)
                lineToRelative(48f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 4.44f, 0f)
                lineToRelative(48f, -32f)
                arcToRelative(4f, 4f, 0f, true, false, -4.44f, -6.66f)
                close()
                moveToRelative(-19.57f, 96f)
                curveToRelative(-7.82f, -5.2f, -15.27f, -8.67f, -26.21f, -8.67f)
                reflectiveCurveToRelative(-18.39f, 3.47f, -26.21f, 8.67f)
                arcToRelative(4f, 4f, 0f, true, false, 4.42f, 6.66f)
                curveTo(113.2f, 182.69f, 119f, 180f, 128f, 180f)
                reflectiveCurveToRelative(14.8f, 2.69f, 21.79f, 7.33f)
                arcToRelative(4f, 4f, 0f, true, false, 4.42f, -6.66f)
                close()
            }
        }.build()
        return _SmileyAngry!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyAngry: ImageVector? = null
