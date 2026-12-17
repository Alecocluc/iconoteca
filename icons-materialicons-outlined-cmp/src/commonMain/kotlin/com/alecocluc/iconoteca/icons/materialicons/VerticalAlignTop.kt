package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.VerticalAlignTop: ImageVector
    get() {
        if (_VerticalAlignTop != null) {
            return _VerticalAlignTop!!
        }
        _VerticalAlignTop = ImageVector.Builder(
            name = "VerticalAlignTop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 11f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(2f)
                verticalLineTo(11f)
                horizontalLineToRelative(3f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                close()
                moveTo(4f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _VerticalAlignTop!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalAlignTop: ImageVector? = null
