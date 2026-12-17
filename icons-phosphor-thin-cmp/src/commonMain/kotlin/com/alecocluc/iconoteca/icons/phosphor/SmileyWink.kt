package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SmileyWink: ImageVector
    get() {
        if (_SmileyWink != null) {
            return _SmileyWink!!
        }
        _SmileyWink = ImageVector.Builder(
            name = "SmileyWink",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveTo(84f, 108f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 84f, 108f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(24f)
                arcTo(4f, 4f, 0f, false, true, 180f, 108f)
                close()
                moveToRelative(-8.54f, 46f)
                curveToRelative(-9.55f, 16.52f, -25.39f, 26f, -43.46f, 26f)
                reflectiveCurveToRelative(-33.91f, -9.48f, -43.46f, -26f)
                arcToRelative(4f, 4f, 0f, false, true, 6.92f, -4f)
                curveToRelative(8.21f, 14.19f, 21.19f, 22f, 36.54f, 22f)
                reflectiveCurveToRelative(28.33f, -7.81f, 36.54f, -22f)
                arcToRelative(4f, 4f, 0f, true, true, 6.92f, 4f)
                close()
            }
        }.build()
        return _SmileyWink!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyWink: ImageVector? = null
