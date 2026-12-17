package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Bungalow: ImageVector
    get() {
        if (_Bungalow != null) {
            return _Bungalow!!
        }
        _Bungalow = ImageVector.Builder(
            name = "Bungalow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(12f, 6.78f)
                lineToRelative(-3f, 4.8f)
                verticalLineTo(19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7.42f)
                lineToRelative(-3f, -4.8f)
                close()
                moveTo(13f, 14f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 14f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(5.1f, 2.56f)
                lineTo(17f, 14.79f)
                verticalLineTo(21f)
                horizontalLineTo(7f)
                verticalLineToRelative(-6.2f)
                lineToRelative(-1.1f, 1.76f)
                lineToRelative(-1.7f, -1.06f)
                lineTo(12f, 3f)
                lineToRelative(7.8f, 12.5f)
                lineToRelative(-1.7f, 1.06f)
                close()
                moveTo(15f, 11.59f)
                lineToRelative(-3f, -4.8f)
                lineToRelative(-3f, 4.8f)
                verticalLineTo(19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7.41f)
                close()
            }
        }.build()
        return _Bungalow!!
    }

@Suppress("ObjectPropertyName")
private var _Bungalow: ImageVector? = null
