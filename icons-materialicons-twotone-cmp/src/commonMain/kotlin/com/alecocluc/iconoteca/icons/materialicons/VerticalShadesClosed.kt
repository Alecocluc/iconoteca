package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.VerticalShadesClosed: ImageVector
    get() {
        if (_VerticalShadesClosed != null) {
            return _VerticalShadesClosed!!
        }
        _VerticalShadesClosed = ImageVector.Builder(
            name = "VerticalShadesClosed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(9.5f, 5f)
                horizontalLineTo(11f)
                verticalLineToRelative(14f)
                horizontalLineTo(9.5f)
                close()
                moveTo(6f, 5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(14f)
                horizontalLineTo(6f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(14f)
                horizontalLineTo(13f)
                close()
                moveToRelative(3.5f, 0f)
                horizontalLineTo(18f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 19f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(7.5f, 19f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(3.5f, 0f)
                horizontalLineTo(9.5f)
                verticalLineTo(5f)
                horizontalLineTo(11f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(3.5f, 0f)
                horizontalLineTo(13f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(3.5f, 0f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(5f)
                horizontalLineTo(18f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _VerticalShadesClosed!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalShadesClosed: ImageVector? = null
