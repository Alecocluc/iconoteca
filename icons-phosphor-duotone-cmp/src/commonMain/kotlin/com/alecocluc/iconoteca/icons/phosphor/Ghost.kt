package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Ghost: ImageVector
    get() {
        if (_Ghost != null) {
            return _Ghost!!
        }
        _Ghost = ImageVector.Builder(
            name = "Ghost",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 120f)
                verticalLineToRelative(96f)
                lineToRelative(-29.33f, -24f)
                lineToRelative(-29.34f, 24f)
                lineTo(128f, 192f)
                lineTo(98.67f, 216f)
                lineTo(69.33f, 192f)
                lineTo(40f, 216f)
                verticalLineTo(120f)
                arcToRelative(88f, 88f, 0f, false, true, 176f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 116f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 112f, 116f)
                close()
                moveToRelative(44f, -12f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 156f, 104f)
                close()
                moveToRelative(68f, 16f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -13.07f, 6.19f)
                lineToRelative(-24.26f, -19.85f)
                lineTo(162.4f, 222.19f)
                arcToRelative(8f, 8f, 0f, false, true, -10.13f, 0f)
                lineTo(128f, 202.34f)
                lineToRelative(-24.27f, 19.85f)
                arcToRelative(8f, 8f, 0f, false, true, -10.13f, 0f)
                lineTo(69.33f, 202.34f)
                lineTo(45.07f, 222.19f)
                arcTo(8f, 8f, 0f, false, true, 32f, 216f)
                verticalLineTo(120f)
                arcToRelative(96f, 96f, 0f, false, true, 192f, 0f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(80f, 80f, 0f, false, false, -160f, 0f)
                verticalLineToRelative(79.12f)
                lineToRelative(16.27f, -13.31f)
                arcToRelative(8f, 8f, 0f, false, true, 10.13f, 0f)
                lineToRelative(24.27f, 19.85f)
                lineToRelative(24.26f, -19.85f)
                arcToRelative(8f, 8f, 0f, false, true, 10.14f, 0f)
                lineToRelative(24.26f, 19.85f)
                lineToRelative(24.27f, -19.85f)
                arcToRelative(8f, 8f, 0f, false, true, 10.13f, 0f)
                lineTo(208f, 199.12f)
                close()
            }
        }.build()
        return _Ghost!!
    }

@Suppress("ObjectPropertyName")
private var _Ghost: ImageVector? = null
