package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ImagesearchRoller: ImageVector
    get() {
        if (_ImagesearchRoller != null) {
            return _ImagesearchRoller!!
        }
        _ImagesearchRoller = ImageVector.Builder(
            name = "ImagesearchRoller",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                verticalLineToRelative(6f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(2f)
                horizontalLineToRelative(14f)
                close()
            }
        }.build()
        return _ImagesearchRoller!!
    }

@Suppress("ObjectPropertyName")
private var _ImagesearchRoller: ImageVector? = null
