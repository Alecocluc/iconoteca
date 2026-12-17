package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Villa: ImageVector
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
            ) {
                moveTo(7f, 21f)
                horizontalLineTo(3f)
                verticalLineTo(8f)
                lineToRelative(13f, -5f)
                verticalLineToRelative(7f)
                horizontalLineTo(7f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(12f, -11f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                horizontalLineTo(9f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _Villa!!
    }

@Suppress("ObjectPropertyName")
private var _Villa: ImageVector? = null
