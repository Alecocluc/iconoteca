package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.GMobiledata: ImageVector
    get() {
        if (_GMobiledata != null) {
            return _GMobiledata!!
        }
        _GMobiledata = ImageVector.Builder(
            name = "GMobiledata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                verticalLineTo(9f)
                horizontalLineToRelative(7f)
                verticalLineTo(7f)
                horizontalLineTo(7f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _GMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _GMobiledata: ImageVector? = null
