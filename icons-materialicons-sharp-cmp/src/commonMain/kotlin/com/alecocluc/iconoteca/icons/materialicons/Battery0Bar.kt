package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Battery0Bar: ImageVector
    get() {
        if (_Battery0Bar != null) {
            return _Battery0Bar!!
        }
        _Battery0Bar = ImageVector.Builder(
            name = "Battery0Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 4f)
                verticalLineToRelative(18f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-2f, 2f)
                horizontalLineTo(9f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Battery0Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Battery0Bar: ImageVector? = null
