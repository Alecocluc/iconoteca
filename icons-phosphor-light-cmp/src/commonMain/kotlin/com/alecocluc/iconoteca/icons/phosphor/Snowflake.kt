package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Snowflake: ImageVector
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
            ) {
                moveTo(221.83f, 150.57f)
                arcToRelative(6f, 6f, 0f, false, true, -4.4f, 7.26f)
                lineToRelative(-26.62f, 6.54f)
                lineToRelative(7f, 26.08f)
                arcToRelative(6f, 6f, 0f, false, true, -4.24f, 7.35f)
                arcToRelative(6.4f, 6.4f, 0f, false, true, -1.55f, 0.2f)
                arcToRelative(6f, 6f, 0f, false, true, -5.8f, -4.45f)
                lineTo(178.27f, 164f)
                lineTo(134f, 138.39f)
                verticalLineToRelative(51.13f)
                lineToRelative(22.24f, 22.24f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(128f, 200.49f)
                lineToRelative(-19.76f, 19.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(122f, 189.52f)
                verticalLineTo(138.39f)
                lineTo(77.73f, 164f)
                lineToRelative(-7.93f, 29.6f)
                arcTo(6f, 6f, 0f, false, true, 64f, 198f)
                arcToRelative(6.4f, 6.4f, 0f, false, true, -1.55f, -0.2f)
                arcToRelative(6f, 6f, 0f, false, true, -4.24f, -7.35f)
                lineToRelative(7f, -26.08f)
                lineToRelative(-26.62f, -6.54f)
                arcToRelative(6f, 6f, 0f, false, true, 2.86f, -11.66f)
                lineToRelative(30.23f, 7.43f)
                lineTo(116f, 128f)
                lineTo(71.66f, 102.4f)
                lineToRelative(-30.23f, 7.43f)
                arcTo(5.88f, 5.88f, 0f, false, true, 40f, 110f)
                arcToRelative(6f, 6f, 0f, false, true, -1.43f, -11.83f)
                lineToRelative(26.62f, -6.54f)
                lineToRelative(-7f, -26.08f)
                arcToRelative(6f, 6f, 0f, true, true, 11.59f, -3.1f)
                lineToRelative(7.93f, 29.6f)
                lineTo(122f, 117.61f)
                verticalLineTo(66.48f)
                lineTo(99.76f, 44.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(128f, 55.51f)
                lineToRelative(19.76f, -19.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(134f, 66.48f)
                verticalLineToRelative(51.13f)
                lineToRelative(44.27f, -25.56f)
                lineToRelative(7.93f, -29.6f)
                arcToRelative(6f, 6f, 0f, true, true, 11.59f, 3.1f)
                lineToRelative(-7f, 26.08f)
                lineToRelative(26.62f, 6.54f)
                arcTo(6f, 6f, 0f, false, true, 216f, 110f)
                arcToRelative(5.88f, 5.88f, 0f, false, true, -1.43f, -0.17f)
                lineToRelative(-30.23f, -7.43f)
                lineTo(140f, 128f)
                lineToRelative(44.34f, 25.6f)
                lineToRelative(30.23f, -7.43f)
                arcTo(6f, 6f, 0f, false, true, 221.83f, 150.57f)
                close()
            }
        }.build()
        return _Snowflake!!
    }

@Suppress("ObjectPropertyName")
private var _Snowflake: ImageVector? = null
