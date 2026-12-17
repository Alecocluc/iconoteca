package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Sos: ImageVector
    get() {
        if (_Sos != null) {
            return _Sos!!
        }
        _Sos = ImageVector.Builder(
            name = "Sos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 7f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(7f)
                verticalLineTo(7f)
                close()
                moveToRelative(-2f, 8f)
                horizontalLineToRelative(-3f)
                verticalLineTo(9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6f)
                close()
                moveTo(1f, 15f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineTo(1f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                horizontalLineTo(1f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(16f, 0f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Sos!!
    }

@Suppress("ObjectPropertyName")
private var _Sos: ImageVector? = null
