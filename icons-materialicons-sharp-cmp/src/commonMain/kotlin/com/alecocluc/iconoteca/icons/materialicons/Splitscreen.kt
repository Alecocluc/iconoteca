package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Splitscreen: ImageVector
    get() {
        if (_Splitscreen != null) {
            return _Splitscreen!!
        }
        _Splitscreen = ImageVector.Builder(
            name = "Splitscreen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4f)
                verticalLineToRelative(5f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(12f)
                moveToRelative(2f, -2f)
                horizontalLineTo(4f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(16f)
                verticalLineTo(2f)
                close()
                moveToRelative(-2f, 13f)
                verticalLineToRelative(5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(12f)
                moveToRelative(2f, -2f)
                horizontalLineTo(4f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Splitscreen!!
    }

@Suppress("ObjectPropertyName")
private var _Splitscreen: ImageVector? = null
