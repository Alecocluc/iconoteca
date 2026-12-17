package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ViewStream: ImageVector
    get() {
        if (_ViewStream != null) {
            return _ViewStream!!
        }
        _ViewStream = ImageVector.Builder(
            name = "ViewStream",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 19f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(6f)
                horizontalLineTo(3f)
                close()
                moveTo(3f, 5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(18f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _ViewStream!!
    }

@Suppress("ObjectPropertyName")
private var _ViewStream: ImageVector? = null
