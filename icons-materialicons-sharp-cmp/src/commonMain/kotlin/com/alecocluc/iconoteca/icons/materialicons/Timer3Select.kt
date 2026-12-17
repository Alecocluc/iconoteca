package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Timer3Select: ImageVector
    get() {
        if (_Timer3Select != null) {
            return _Timer3Select!!
        }
        _Timer3Select = ImageVector.Builder(
            name = "Timer3Select",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(6f)
                close()
                moveTo(4f, 5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                verticalLineTo(16f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(9f)
                verticalLineTo(5f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _Timer3Select!!
    }

@Suppress("ObjectPropertyName")
private var _Timer3Select: ImageVector? = null
