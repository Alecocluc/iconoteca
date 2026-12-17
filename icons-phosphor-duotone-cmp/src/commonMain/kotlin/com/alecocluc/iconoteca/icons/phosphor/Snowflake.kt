package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Snowflake: ImageVector
    get() {
        if (_Snowflake != null) {
            return _Snowflake!!
        }
        _Snowflake = ImageVector.Builder(
            name = "Snowflake",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(220f, 128f)
                arcToRelative(92f, 92f, 0f, true, true, -92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 220f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.77f, 150.09f)
                arcToRelative(8f, 8f, 0f, false, true, -5.86f, 9.68f)
                lineToRelative(-24.64f, 6f)
                lineToRelative(6.46f, 24.11f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, 9.8f)
                arcTo(8.25f, 8.25f, 0f, false, true, 192f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -7.72f, -5.93f)
                lineToRelative(-7.72f, -28.8f)
                lineTo(136f, 141.86f)
                verticalLineToRelative(46.83f)
                lineToRelative(21.66f, 21.65f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(128f, 203.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(120f, 188.69f)
                verticalLineTo(141.86f)
                lineTo(79.45f, 165.27f)
                lineToRelative(-7.72f, 28.8f)
                arcTo(8f, 8f, 0f, false, true, 64f, 200f)
                arcToRelative(8.25f, 8.25f, 0f, false, true, -2.08f, -0.27f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -9.8f)
                lineToRelative(6.46f, -24.11f)
                lineToRelative(-24.64f, -6f)
                arcToRelative(8f, 8f, 0f, false, true, 3.82f, -15.54f)
                lineToRelative(29.45f, 7.23f)
                lineTo(112f, 128f)
                lineTo(71.36f, 104.54f)
                lineToRelative(-29.45f, 7.23f)
                arcTo(7.85f, 7.85f, 0f, false, true, 40f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, -1.91f, -15.77f)
                lineToRelative(24.64f, -6f)
                lineTo(56.27f, 66.07f)
                arcToRelative(8f, 8f, 0f, false, true, 15.46f, -4.14f)
                lineToRelative(7.72f, 28.8f)
                lineTo(120f, 114.14f)
                verticalLineTo(67.31f)
                lineTo(98.34f, 45.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 52.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(136f, 67.31f)
                verticalLineToRelative(46.83f)
                lineToRelative(40.55f, -23.41f)
                lineToRelative(7.72f, -28.8f)
                arcToRelative(8f, 8f, 0f, false, true, 15.46f, 4.14f)
                lineToRelative(-6.46f, 24.11f)
                lineToRelative(24.64f, 6f)
                arcTo(8f, 8f, 0f, false, true, 216f, 112f)
                arcToRelative(7.85f, 7.85f, 0f, false, true, -1.91f, -0.23f)
                lineToRelative(-29.45f, -7.23f)
                lineTo(144f, 128f)
                lineToRelative(40.64f, 23.46f)
                lineToRelative(29.45f, -7.23f)
                arcTo(8f, 8f, 0f, false, true, 223.77f, 150.09f)
                close()
            }
        }.build()
        return _Snowflake!!
    }

@Suppress("ObjectPropertyName")
private var _Snowflake: ImageVector? = null
