package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._7k: ImageVector
    get() {
        if (__7k != null) {
            return __7k!!
        }
        __7k = ImageVector.Builder(
            name = "_7k",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                close()
                moveTo(9.5f, 15f)
                horizontalLineTo(7.75f)
                lineToRelative(1.38f, -4.5f)
                horizontalLineTo(6.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(4.86f)
                lineTo(9.5f, 15f)
                close()
                moveToRelative(8.5f, 0f)
                horizontalLineToRelative(-1.75f)
                lineToRelative(-1.75f, -2.25f)
                verticalLineTo(15f)
                horizontalLineTo(13f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.25f)
                lineTo(16.25f, 9f)
                horizontalLineTo(18f)
                lineToRelative(-2.25f, 3f)
                lineTo(18f, 15f)
                close()
            }
        }.build()
        return __7k!!
    }

@Suppress("ObjectPropertyName")
private var __7k: ImageVector? = null
