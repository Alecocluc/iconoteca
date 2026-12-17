package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.EMobiledata: ImageVector
    get() {
        if (_EMobiledata != null) {
            return _EMobiledata!!
        }
        _EMobiledata = ImageVector.Builder(
            name = "EMobiledata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9f)
                verticalLineTo(7f)
                horizontalLineTo(8f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-6f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _EMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _EMobiledata: ImageVector? = null
