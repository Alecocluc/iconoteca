package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ViewCarousel: ImageVector
    get() {
        if (_ViewCarousel != null) {
            return _ViewCarousel!!
        }
        _ViewCarousel = ImageVector.Builder(
            name = "ViewCarousel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(10f)
                horizontalLineTo(2f)
                verticalLineTo(7f)
                close()
                moveToRelative(5f, 12f)
                horizontalLineToRelative(10f)
                verticalLineTo(5f)
                horizontalLineTo(7f)
                verticalLineToRelative(14f)
                close()
                moveTo(9f, 7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                close()
                moveToRelative(9f, 0f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(-4f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _ViewCarousel!!
    }

@Suppress("ObjectPropertyName")
private var _ViewCarousel: ImageVector? = null
