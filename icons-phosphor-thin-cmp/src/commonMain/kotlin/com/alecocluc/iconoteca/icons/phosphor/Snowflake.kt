package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Snowflake: ImageVector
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
                moveTo(219.88f, 151.05f)
                arcToRelative(4f, 4f, 0f, false, true, -2.93f, 4.83f)
                lineToRelative(-28.6f, 7f)
                lineTo(195.86f, 191f)
                arcToRelative(4f, 4f, 0f, false, true, -2.83f, 4.9f)
                arcToRelative(3.65f, 3.65f, 0f, false, true, -1f, 0.14f)
                arcToRelative(4f, 4f, 0f, false, true, -3.86f, -3f)
                lineTo(180f, 162.64f)
                lineToRelative(-48f, -27.71f)
                verticalLineToRelative(55.41f)
                lineToRelative(22.83f, 22.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(128f, 197.66f)
                lineToRelative(-21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(124f, 190.34f)
                verticalLineTo(134.93f)
                lineTo(76f, 162.64f)
                lineTo(67.86f, 193f)
                arcTo(4f, 4f, 0f, false, true, 64f, 196f)
                arcToRelative(3.65f, 3.65f, 0f, false, true, -1f, -0.14f)
                arcToRelative(4f, 4f, 0f, false, true, -2.83f, -4.9f)
                lineToRelative(7.51f, -28.05f)
                lineToRelative(-28.6f, -7f)
                arcTo(4f, 4f, 0f, true, true, 41f, 148.12f)
                lineToRelative(31f, 7.61f)
                lineTo(120f, 128f)
                lineTo(72f, 100.27f)
                lineToRelative(-31f, 7.61f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, -1f, 0.12f)
                arcToRelative(4f, 4f, 0f, false, true, -1f, -7.88f)
                lineToRelative(28.6f, -7f)
                lineTo(60.14f, 65f)
                arcTo(4f, 4f, 0f, false, true, 67.86f, 63f)
                lineTo(76f, 93.36f)
                lineToRelative(48f, 27.71f)
                verticalLineTo(65.66f)
                lineTo(101.17f, 42.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(128f, 58.34f)
                lineToRelative(21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineTo(132f, 65.66f)
                verticalLineToRelative(55.41f)
                lineToRelative(48f, -27.71f)
                lineTo(188.14f, 63f)
                arcTo(4f, 4f, 0f, false, true, 195.86f, 65f)
                lineToRelative(-7.51f, 28.05f)
                lineToRelative(28.6f, 7f)
                arcTo(4f, 4f, 0f, false, true, 216f, 108f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, -1f, -0.12f)
                lineToRelative(-31f, -7.61f)
                lineTo(136f, 128f)
                lineToRelative(48f, 27.73f)
                lineToRelative(31f, -7.61f)
                arcTo(4f, 4f, 0f, false, true, 219.88f, 151.05f)
                close()
            }
        }.build()
        return _Snowflake!!
    }

@Suppress("ObjectPropertyName")
private var _Snowflake: ImageVector? = null
