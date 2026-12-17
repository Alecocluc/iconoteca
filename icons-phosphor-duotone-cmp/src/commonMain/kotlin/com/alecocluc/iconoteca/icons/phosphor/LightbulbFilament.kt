package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LightbulbFilament: ImageVector
    get() {
        if (_LightbulbFilament != null) {
            return _LightbulbFilament!!
        }
        _LightbulbFilament = ImageVector.Builder(
            name = "LightbulbFilament",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 104f)
                arcToRelative(79.86f, 79.86f, 0f, false, true, -30.59f, 62.92f)
                arcTo(24.29f, 24.29f, 0f, false, false, 168f, 186f)
                verticalLineToRelative(6f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineToRelative(-6f)
                arcToRelative(24.11f, 24.11f, 0f, false, false, -9.3f, -19f)
                arcTo(79.87f, 79.87f, 0f, false, true, 48f, 104.45f)
                curveTo(47.76f, 61.09f, 82.72f, 25f, 126.07f, 24f)
                arcTo(80f, 80f, 0f, false, true, 208f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 232f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(80f)
                arcTo(8f, 8f, 0f, false, true, 176f, 232f)
                close()
                moveToRelative(40f, -128f)
                arcToRelative(87.55f, 87.55f, 0f, false, true, -33.64f, 69.21f)
                arcTo(16.24f, 16.24f, 0f, false, false, 176f, 186f)
                verticalLineToRelative(6f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineToRelative(-6f)
                arcToRelative(16f, 16f, 0f, false, false, -6.23f, -12.66f)
                arcTo(87.59f, 87.59f, 0f, false, true, 40f, 104.5f)
                curveTo(39.74f, 56.83f, 78.26f, 17.15f, 125.88f, 16f)
                arcTo(88f, 88f, 0f, false, true, 216f, 104f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(72f, 72f, 0f, false, false, -73.74f, -72f)
                curveToRelative(-39f, 0.92f, -70.47f, 33.39f, -70.26f, 72.39f)
                arcToRelative(71.64f, 71.64f, 0f, false, false, 27.64f, 56.3f)
                horizontalLineToRelative(0f)
                arcTo(32f, 32f, 0f, false, true, 96f, 186f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(24f)
                verticalLineTo(147.31f)
                lineTo(90.34f, 117.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 132.69f)
                lineToRelative(26.34f, -26.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(136f, 147.31f)
                verticalLineTo(192f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(-6f)
                arcToRelative(32.12f, 32.12f, 0f, false, true, 12.47f, -25.35f)
                arcTo(71.65f, 71.65f, 0f, false, false, 200f, 104f)
                close()
            }
        }.build()
        return _LightbulbFilament!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbFilament: ImageVector? = null
