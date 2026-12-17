package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WidthNormal: ImageVector
    get() {
        if (_WidthNormal != null) {
            return _WidthNormal!!
        }
        _WidthNormal = ImageVector.Builder(
            name = "WidthNormal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                close()
                moveTo(4f, 6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(16f, 12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _WidthNormal!!
    }

@Suppress("ObjectPropertyName")
private var _WidthNormal: ImageVector? = null
