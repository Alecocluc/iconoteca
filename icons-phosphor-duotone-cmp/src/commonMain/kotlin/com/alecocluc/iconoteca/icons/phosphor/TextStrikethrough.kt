package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TextStrikethrough: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 72f)
                lineToRelative(-55.31f, 51.05f)
                curveToRelative(-24f, -6.7f, -45.58f, -14.26f, -45.58f, -35f)
                curveToRelative(0f, -22.09f, 22f, -40f, 52.89f, -40f)
                curveTo(151.2f, 48f, 168.37f, 57.64f, 176f, 72f)
                close()
                moveToRelative(-55.31f, 51.05f)
                lineTo(72f, 168f)
                curveToRelative(0f, 22.09f, 25.07f, 40f, 56f, 40f)
                reflectiveCurveToRelative(56f, -17.91f, 56f, -40f)
                curveTo(184f, 138.43f, 150.52f, 131.4f, 120.69f, 123.05f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(175.93f)
                curveToRelative(9.19f, 7.11f, 16.07f, 17.2f, 16.07f, 32f)
                curveToRelative(0f, 13.34f, -7f, 25.7f, -19.75f, 34.79f)
                curveTo(160.33f, 211.31f, 144.61f, 216f, 128f, 216f)
                reflectiveCurveToRelative(-32.33f, -4.69f, -44.25f, -13.21f)
                curveTo(71f, 193.7f, 64f, 181.34f, 64f, 168f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                curveToRelative(0f, 17.35f, 22f, 32f, 48f, 32f)
                reflectiveCurveToRelative(48f, -14.65f, 48f, -32f)
                curveToRelative(0f, -14.85f, -10.54f, -23.58f, -38.77f, -32f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 128f)
                close()
                moveTo(76.33f, 104f)
                arcToRelative(8f, 8f, 0f, false, false, 7.61f, -10.49f)
                arcTo(17.3f, 17.3f, 0f, false, true, 83.11f, 88f)
                curveToRelative(0f, -18.24f, 19.3f, -32f, 44.89f, -32f)
                curveToRelative(18.84f, 0f, 34.16f, 7.42f, 41f, 19.85f)
                arcToRelative(8f, 8f, 0f, false, false, 14f, -7.7f)
                curveTo(173.33f, 50.52f, 152.77f, 40f, 128f, 40f)
                curveTo(93.29f, 40f, 67.11f, 60.63f, 67.11f, 88f)
                arcToRelative(33.73f, 33.73f, 0f, false, false, 1.62f, 10.49f)
                arcTo(8f, 8f, 0f, false, false, 76.33f, 104f)
                close()
            }
        }.build()
        return _TextStrikethrough!!
    }

@Suppress("ObjectPropertyName")
private var _TextStrikethrough: ImageVector? = null
