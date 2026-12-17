package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MoonStars: ImageVector
    get() {
        if (_MoonStars != null) {
            return _MoonStars!!
        }
        _MoonStars = ImageVector.Builder(
            name = "MoonStars",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 96f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(214f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(102f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(18f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(90f)
                horizontalLineToRelative(18f)
                arcTo(6f, 6f, 0f, false, true, 238f, 96f)
                close()
                moveTo(144f, 54f)
                horizontalLineToRelative(10f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(54f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(166f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(71.25f, 100.28f)
                arcToRelative(6f, 6f, 0f, false, true, 1.07f, 6f)
                arcTo(94f, 94f, 0f, true, true, 95.76f, 39.68f)
                arcToRelative(6f, 6f, 0f, false, true, 7.94f, 6.79f)
                arcTo(90.11f, 90.11f, 0f, false, false, 192f, 154f)
                arcToRelative(90.9f, 90.9f, 0f, false, false, 17.53f, -1.7f)
                arcTo(6f, 6f, 0f, false, true, 215.25f, 154.28f)
                close()
                moveToRelative(-14.37f, 11.34f)
                quadToRelative(-4.42f, 0.38f, -8.88f, 0.38f)
                arcTo(102.12f, 102.12f, 0f, false, true, 90f, 64f)
                quadToRelative(0f, -4.45f, 0.38f, -8.88f)
                arcToRelative(82f, 82f, 0f, true, false, 110.5f, 110.5f)
                close()
            }
        }.build()
        return _MoonStars!!
    }

@Suppress("ObjectPropertyName")
private var _MoonStars: ImageVector? = null
