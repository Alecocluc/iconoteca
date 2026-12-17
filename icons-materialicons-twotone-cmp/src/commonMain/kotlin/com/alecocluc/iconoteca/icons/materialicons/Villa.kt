package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Villa: ImageVector
    get() {
        if (_Villa != null) {
            return _Villa!!
        }
        _Villa = ImageVector.Builder(
            name = "Villa",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(5f, 9.37f)
                lineToRelative(9f, -3.46f)
                verticalLineTo(12f)
                horizontalLineTo(9f)
                verticalLineToRelative(7f)
                horizontalLineTo(5f)
                verticalLineTo(9.37f)
                close()
                moveTo(19f, 19f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 10f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(3f)
                lineTo(3f, 8f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(5f, 9.37f)
                lineToRelative(9f, -3.46f)
                verticalLineTo(12f)
                horizontalLineTo(9f)
                verticalLineToRelative(7f)
                horizontalLineTo(5f)
                verticalLineTo(9.37f)
                close()
                moveTo(19f, 19f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _Villa!!
    }

@Suppress("ObjectPropertyName")
private var _Villa: ImageVector? = null
