package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kirby: ImageVector
    get() {
        if (_Kirby != null) {
            return _Kirby!!
        }
        _Kirby = ImageVector.Builder(
            name = "Kirby",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.571f, 12f)
                lineToRelative(-2.857f, 1.48f)
                verticalLineToRelative(0.234f)
                horizontalLineToRelative(2.857f)
                verticalLineTo(16f)
                horizontalLineTo(7.43f)
                verticalLineToRelative(-2.286f)
                horizontalLineToRelative(2.857f)
                verticalLineToRelative(-0.25f)
                lineTo(7.429f, 12f)
                verticalLineTo(9.143f)
                lineTo(12f, 11.598f)
                lineToRelative(4.571f, -2.455f)
                moveTo(12f, 0f)
                lineToRelative(10.286f, 5.999f)
                verticalLineTo(18f)
                lineTo(12f, 24f)
                lineTo(1.714f, 18.001f)
                verticalLineTo(6f)
                close()
                moveTo(2.857f, 6.682f)
                verticalLineToRelative(10.636f)
                lineTo(12f, 22.651f)
                lineToRelative(9.143f, -5.333f)
                verticalLineTo(6.682f)
                lineTo(12f, 1.349f)
                close()
            }
        }.build()
        return _Kirby!!
    }

@Suppress("ObjectPropertyName")
private var _Kirby: ImageVector? = null
