package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextStrikethrough: ImageVector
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
                moveTo(220f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(161.16f)
                curveToRelative(15.45f, 7.24f, 26.84f, 17.8f, 26.84f, 36f)
                curveToRelative(0f, 24.26f, -26.92f, 44f, -60f, 44f)
                reflectiveCurveToRelative(-60f, -19.74f, -60f, -44f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                curveToRelative(0f, 19.85f, 23.33f, 36f, 52f, 36f)
                reflectiveCurveToRelative(52f, -16.15f, 52f, -36f)
                curveToRelative(0f, -19.54f, -16.13f, -28.3f, -42.18f, -36f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 128f)
                close()
                moveTo(76.33f, 100f)
                arcToRelative(3.85f, 3.85f, 0f, false, false, 1.25f, -0.2f)
                arcToRelative(4f, 4f, 0f, false, false, 2.55f, -5f)
                arcToRelative(21.9f, 21.9f, 0f, false, true, -1f, -6.75f)
                curveToRelative(0f, -20.52f, 21f, -36f, 48.89f, -36f)
                curveToRelative(20.32f, 0f, 37f, 8.2f, 44.49f, 21.92f)
                arcToRelative(4f, 4f, 0f, false, false, 7f, -3.85f)
                curveTo(170.54f, 53.75f, 151.29f, 44f, 128f, 44f)
                curveTo(95.57f, 44f, 71.11f, 62.92f, 71.11f, 88f)
                arcToRelative(29.76f, 29.76f, 0f, false, false, 1.42f, 9.25f)
                arcTo(4f, 4f, 0f, false, false, 76.33f, 100f)
                close()
            }
        }.build()
        return _TextStrikethrough!!
    }

@Suppress("ObjectPropertyName")
private var _TextStrikethrough: ImageVector? = null
