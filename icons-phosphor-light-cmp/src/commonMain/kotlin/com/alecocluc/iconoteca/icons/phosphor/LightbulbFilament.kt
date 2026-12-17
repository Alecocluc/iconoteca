package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LightbulbFilament: ImageVector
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
            ) {
                moveTo(174f, 232f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(80f)
                arcTo(6f, 6f, 0f, false, true, 174f, 232f)
                close()
                moveToRelative(40f, -128f)
                arcToRelative(85.56f, 85.56f, 0f, false, true, -32.88f, 67.64f)
                arcTo(18.23f, 18.23f, 0f, false, false, 174f, 186f)
                verticalLineToRelative(6f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(96f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineToRelative(-6f)
                arcToRelative(18f, 18f, 0f, false, false, -7f, -14.23f)
                horizontalLineToRelative(0f)
                arcToRelative(85.59f, 85.59f, 0f, false, true, -33f, -67.25f)
                curveTo(41.74f, 57.91f, 79.39f, 19.12f, 125.93f, 18f)
                arcTo(86f, 86f, 0f, false, true, 214f, 104f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(74f, 74f, 0f, false, false, -75.79f, -74f)
                curveTo(86.17f, 31f, 53.78f, 64.34f, 54f, 104.42f)
                arcToRelative(73.67f, 73.67f, 0f, false, false, 28.4f, 57.87f)
                arcTo(29.92f, 29.92f, 0f, false, true, 94f, 186f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(26f)
                verticalLineTo(146.49f)
                lineTo(91.76f, 116.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(128f, 135.52f)
                lineToRelative(27.76f, -27.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(134f, 146.49f)
                verticalLineTo(194f)
                horizontalLineToRelative(26f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-6f)
                arcToRelative(30.18f, 30.18f, 0f, false, true, 11.7f, -23.78f)
                arcTo(73.59f, 73.59f, 0f, false, false, 202f, 104f)
                close()
            }
        }.build()
        return _LightbulbFilament!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbFilament: ImageVector? = null
