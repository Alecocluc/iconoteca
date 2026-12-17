package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextStrikethrough: ImageVector
    get() {
        if (_TextStrikethrough != null) {
            return _TextStrikethrough!!
        }
        _TextStrikethrough = ImageVector.Builder(
            name = "TextStrikethrough",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(185.86f)
                arcTo(41.48f, 41.48f, 0f, false, true, 196f, 168f)
                curveToRelative(0f, 14.45f, -7.81f, 28.32f, -21.43f, 38.05f)
                curveTo(162f, 215.05f, 145.44f, 220f, 128f, 220f)
                reflectiveCurveToRelative(-34f, -4.95f, -46.57f, -13.95f)
                curveTo(67.81f, 196.32f, 60f, 182.45f, 60f, 168f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                curveToRelative(0f, 15.18f, 20.15f, 28f, 44f, 28f)
                reflectiveCurveToRelative(44f, -12.82f, 44f, -28f)
                curveToRelative(0f, -12.76f, -9.3f, -20.18f, -35.35f, -28f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 128f)
                close()
                moveTo(75.11f, 100f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                curveToRelative(0f, -16f, 17.58f, -28f, 40.89f, -28f)
                curveToRelative(17.36f, 0f, 31.37f, 6.65f, 37.48f, 17.78f)
                arcToRelative(12f, 12f, 0f, false, false, 21f, -11.56f)
                curveTo(176.13f, 47.3f, 154.25f, 36f, 128f, 36f)
                curveTo(91f, 36f, 63.11f, 58.35f, 63.11f, 88f)
                arcTo(12f, 12f, 0f, false, false, 75.11f, 100f)
                close()
            }
        }.build()
        return _TextStrikethrough!!
    }

@Suppress("ObjectPropertyName")
private var _TextStrikethrough: ImageVector? = null
