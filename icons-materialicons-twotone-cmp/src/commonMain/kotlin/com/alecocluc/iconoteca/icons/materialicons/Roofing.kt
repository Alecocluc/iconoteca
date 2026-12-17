package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Roofing: ImageVector
    get() {
        if (_Roofing != null) {
            return _Roofing!!
        }
        _Roofing = ImageVector.Builder(
            name = "Roofing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(11f, 16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 18f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(2f, -4f)
                horizontalLineTo(9f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(4f, -4.7f)
                verticalLineTo(4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2.6f)
                lineTo(12f, 3f)
                lineTo(2f, 12f)
                horizontalLineToRelative(3f)
                lineToRelative(7f, -6.31f)
                lineTo(19f, 12f)
                horizontalLineToRelative(3f)
                lineToRelative(-3f, -2.7f)
                close()
            }
        }.build()
        return _Roofing!!
    }

@Suppress("ObjectPropertyName")
private var _Roofing: ImageVector? = null
