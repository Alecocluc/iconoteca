package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MoonStars: ImageVector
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
                moveTo(244f, 96f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(220f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(108f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(12f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(84f)
                horizontalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 244f, 96f)
                close()
                moveTo(144f, 60f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(60f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineToRelative(-4f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(75.81f, 90.38f)
                arcTo(12f, 12f, 0f, false, true, 222f, 162.3f)
                arcTo(100f, 100f, 0f, true, true, 93.7f, 34f)
                arcToRelative(12f, 12f, 0f, false, true, 15.89f, 13.6f)
                arcTo(85.12f, 85.12f, 0f, false, false, 108f, 64f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, 84f)
                arcToRelative(85.22f, 85.22f, 0f, false, false, 16.37f, -1.59f)
                arcTo(12f, 12f, 0f, false, true, 219.81f, 150.38f)
                close()
                moveTo(190f, 172f)
                arcTo(108.13f, 108.13f, 0f, false, true, 84f, 66f)
                arcTo(76f, 76f, 0f, true, false, 190f, 172f)
                close()
            }
        }.build()
        return _MoonStars!!
    }

@Suppress("ObjectPropertyName")
private var _MoonStars: ImageVector? = null
