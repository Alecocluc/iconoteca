package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ViewComfy: ImageVector
    get() {
        if (_ViewComfy != null) {
            return _ViewComfy!!
        }
        _ViewComfy = ImageVector.Builder(
            name = "ViewComfy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                horizontalLineTo(2f)
                close()
                moveToRelative(8f, 16f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-7f)
                horizontalLineTo(10f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(-8f, 0f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-7f)
                horizontalLineTo(2f)
                verticalLineToRelative(7f)
                close()
            }
        }.build()
        return _ViewComfy!!
    }

@Suppress("ObjectPropertyName")
private var _ViewComfy: ImageVector? = null
