package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AutoAwesomeMosaic: ImageVector
    get() {
        if (_AutoAwesomeMosaic != null) {
            return _AutoAwesomeMosaic!!
        }
        _AutoAwesomeMosaic = ImageVector.Builder(
            name = "AutoAwesomeMosaic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 21f)
                horizontalLineToRelative(8f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                close()
                moveTo(21f, 3f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                verticalLineTo(3f)
                close()
                moveToRelative(-8f, 18f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _AutoAwesomeMosaic!!
    }

@Suppress("ObjectPropertyName")
private var _AutoAwesomeMosaic: ImageVector? = null
