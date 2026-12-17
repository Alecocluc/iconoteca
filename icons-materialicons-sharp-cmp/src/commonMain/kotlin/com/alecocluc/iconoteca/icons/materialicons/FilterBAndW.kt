package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FilterBAndW: ImageVector
    get() {
        if (_FilterBAndW != null) {
            return _FilterBAndW!!
        }
        _FilterBAndW = ImageVector.Builder(
            name = "FilterBAndW",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                close()
                moveToRelative(-2f, 16f)
                lineToRelative(-7f, -8f)
                verticalLineToRelative(8f)
                horizontalLineTo(5f)
                lineToRelative(7f, -8f)
                verticalLineTo(5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _FilterBAndW!!
    }

@Suppress("ObjectPropertyName")
private var _FilterBAndW: ImageVector? = null
