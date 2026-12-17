package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FormatQuote: ImageVector
    get() {
        if (_FormatQuote != null) {
            return _FormatQuote!!
        }
        _FormatQuote = ImageVector.Builder(
            name = "FormatQuote",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16.62f, 16f)
                horizontalLineToRelative(0.76f)
                lineTo(19f, 12.76f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3.62f)
                close()
                moveToRelative(-10f, 0f)
                horizontalLineToRelative(0.76f)
                lineTo(9f, 12.76f)
                verticalLineTo(8f)
                horizontalLineTo(5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3.62f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.62f, 18f)
                lineTo(21f, 13.24f)
                verticalLineTo(6f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2.38f)
                lineToRelative(-2f, 4f)
                horizontalLineToRelative(5.24f)
                close()
                moveTo(15f, 12f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4.76f)
                lineTo(17.38f, 16f)
                horizontalLineToRelative(-0.76f)
                lineToRelative(2f, -4f)
                horizontalLineTo(15f)
                close()
                moveTo(3.38f, 18f)
                horizontalLineToRelative(5.24f)
                lineTo(11f, 13.24f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2.38f)
                lineToRelative(-2f, 4f)
                close()
                moveTo(5f, 12f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4.76f)
                lineTo(7.38f, 16f)
                horizontalLineToRelative(-0.76f)
                lineToRelative(2f, -4f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _FormatQuote!!
    }

@Suppress("ObjectPropertyName")
private var _FormatQuote: ImageVector? = null
