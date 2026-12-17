package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Shop2: ImageVector
    get() {
        if (_Shop2 != null) {
            return _Shop2!!
        }
        _Shop2 = ImageVector.Builder(
            name = "Shop2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 9f)
                horizontalLineTo(1f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 5f)
                verticalLineTo(1f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(18f)
                verticalLineTo(5f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-6f, -2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                close()
                moveToRelative(0f, 12f)
                verticalLineTo(8f)
                lineToRelative(5.5f, 3.5f)
                lineTo(12f, 15f)
                close()
            }
        }.build()
        return _Shop2!!
    }

@Suppress("ObjectPropertyName")
private var _Shop2: ImageVector? = null
