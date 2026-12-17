package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Snowflake: ImageVector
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
                moveTo(227.65f, 149.14f)
                arcToRelative(12f, 12f, 0f, false, true, -8.79f, 14.51f)
                lineToRelative(-20.67f, 5.08f)
                lineToRelative(5.4f, 20.16f)
                arcToRelative(12f, 12f, 0f, false, true, -23.18f, 6.22f)
                lineToRelative(-7.29f, -27.2f)
                lineTo(140f, 148.78f)
                verticalLineTo(187f)
                lineToRelative(20.48f, 20.48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(128f, 209f)
                lineToRelative(-15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(116f, 187f)
                verticalLineTo(148.78f)
                lineTo(82.88f, 167.91f)
                lineToRelative(-7.29f, 27.2f)
                arcToRelative(12f, 12f, 0f, false, true, -23.18f, -6.22f)
                lineToRelative(5.4f, -20.16f)
                lineToRelative(-20.67f, -5.08f)
                arcToRelative(12f, 12f, 0f, true, true, 5.72f, -23.3f)
                lineToRelative(27.89f, 6.85f)
                lineTo(104f, 128f)
                lineTo(70.75f, 108.8f)
                lineToRelative(-27.89f, 6.85f)
                arcTo(11.8f, 11.8f, 0f, false, true, 40f, 116f)
                arcToRelative(12f, 12f, 0f, false, true, -2.85f, -23.65f)
                lineToRelative(20.67f, -5.08f)
                lineToRelative(-5.4f, -20.16f)
                arcToRelative(12f, 12f, 0f, false, true, 23.18f, -6.22f)
                lineToRelative(7.29f, 27.2f)
                lineTo(116f, 107.21f)
                verticalLineTo(69f)
                lineTo(95.52f, 48.48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(128f, 47f)
                lineToRelative(15.51f, -15.52f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                lineTo(140f, 69f)
                verticalLineToRelative(38.24f)
                lineToRelative(33.12f, -19.12f)
                lineToRelative(7.29f, -27.2f)
                arcToRelative(12f, 12f, 0f, false, true, 23.18f, 6.22f)
                lineToRelative(-5.4f, 20.16f)
                lineToRelative(20.67f, 5.08f)
                arcTo(12f, 12f, 0f, false, true, 216f, 116f)
                arcToRelative(11.8f, 11.8f, 0f, false, true, -2.87f, -0.35f)
                lineToRelative(-27.89f, -6.85f)
                lineTo(152f, 128f)
                lineToRelative(33.25f, 19.2f)
                lineToRelative(27.89f, -6.85f)
                arcTo(12f, 12f, 0f, false, true, 227.65f, 149.14f)
                close()
            }
        }.build()
        return _Snowflake!!
    }

@Suppress("ObjectPropertyName")
private var _Snowflake: ImageVector? = null
