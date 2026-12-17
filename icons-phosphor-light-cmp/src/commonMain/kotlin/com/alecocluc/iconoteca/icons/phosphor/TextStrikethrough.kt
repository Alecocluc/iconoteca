package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextStrikethrough: ImageVector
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
                moveTo(222f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(169.45f)
                curveToRelative(11.28f, 6.92f, 20.55f, 17.38f, 20.55f, 34f)
                curveToRelative(0f, 25.36f, -27.81f, 46f, -62f, 46f)
                reflectiveCurveToRelative(-62f, -20.64f, -62f, -46f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                curveToRelative(0f, 18.75f, 22.43f, 34f, 50f, 34f)
                reflectiveCurveToRelative(50f, -15.25f, 50f, -34f)
                curveToRelative(0f, -18.23f, -15.46f, -26.59f, -40.47f, -34f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 128f)
                close()
                moveTo(76.33f, 102f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, 1.88f, -0.3f)
                arcTo(6f, 6f, 0f, false, false, 82f, 94.13f)
                arcTo(19.74f, 19.74f, 0f, false, true, 81.11f, 88f)
                curveToRelative(0f, -19.38f, 20.16f, -34f, 46.89f, -34f)
                curveToRelative(19.58f, 0f, 35.56f, 7.81f, 42.74f, 20.89f)
                arcToRelative(6f, 6f, 0f, false, false, 10.52f, -5.78f)
                curveTo(171.94f, 52.13f, 152f, 42f, 128f, 42f)
                curveTo(94.43f, 42f, 69.11f, 61.77f, 69.11f, 88f)
                arcToRelative(31.62f, 31.62f, 0f, false, false, 1.52f, 9.87f)
                arcTo(6f, 6f, 0f, false, false, 76.33f, 102f)
                close()
            }
        }.build()
        return _TextStrikethrough!!
    }

@Suppress("ObjectPropertyName")
private var _TextStrikethrough: ImageVector? = null
