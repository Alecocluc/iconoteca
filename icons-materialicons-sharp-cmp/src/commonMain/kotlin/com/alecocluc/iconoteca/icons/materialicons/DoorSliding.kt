package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DoorSliding: ImageVector
    get() {
        if (_DoorSliding != null) {
            return _DoorSliding!!
        }
        _DoorSliding = ImageVector.Builder(
            name = "DoorSliding",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 19f)
                verticalLineTo(3f)
                horizontalLineToRelative(-7.25f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-10f, -6f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _DoorSliding!!
    }

@Suppress("ObjectPropertyName")
private var _DoorSliding: ImageVector? = null
