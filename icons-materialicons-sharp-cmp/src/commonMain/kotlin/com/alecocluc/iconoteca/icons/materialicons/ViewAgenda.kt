package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ViewAgenda: ImageVector
    get() {
        if (_ViewAgenda != null) {
            return _ViewAgenda!!
        }
        _ViewAgenda = ImageVector.Builder(
            name = "ViewAgenda",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 13f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(8f)
                horizontalLineTo(3f)
                close()
                moveTo(3f, 3f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(8f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _ViewAgenda!!
    }

@Suppress("ObjectPropertyName")
private var _ViewAgenda: ImageVector? = null
