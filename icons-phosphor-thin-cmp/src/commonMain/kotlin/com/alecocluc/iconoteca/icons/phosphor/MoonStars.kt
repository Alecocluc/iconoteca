package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MoonStars: ImageVector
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
                moveTo(236f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(212f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(100f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(20f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(92f)
                horizontalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 236f, 96f)
                close()
                moveTo(144f, 52f)
                horizontalLineToRelative(12f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(52f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(164f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(69.73f, 103.58f)
                arcToRelative(4f, 4f, 0f, false, true, 0.71f, 4f)
                arcToRelative(92f, 92f, 0f, true, true, -118f, -118f)
                arcToRelative(4f, 4f, 0f, false, true, 5.29f, 4.54f)
                arcTo(93.18f, 93.18f, 0f, false, false, 100f, 64f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, 92f, 92f)
                arcToRelative(93.18f, 93.18f, 0f, false, false, 17.91f, -1.74f)
                arcTo(4f, 4f, 0f, false, true, 213.73f, 155.58f)
                close()
                moveToRelative(-9.46f, 7.67f)
                arcTo(100f, 100f, 0f, false, true, 92.75f, 51.73f)
                arcTo(84f, 84f, 0f, true, false, 204.27f, 163.25f)
                close()
            }
        }.build()
        return _MoonStars!!
    }

@Suppress("ObjectPropertyName")
private var _MoonStars: ImageVector? = null
