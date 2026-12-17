package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Timer10Select: ImageVector
    get() {
        if (_Timer10Select != null) {
            return _Timer10Select!!
        }
        _Timer10Select = ImageVector.Builder(
            name = "Timer10Select",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                moveToRelative(3f, -3f)
                horizontalLineTo(7f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(9f)
                verticalLineTo(5f)
                close()
                moveTo(1f, 8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                horizontalLineTo(1f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(22f, 3f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Timer10Select!!
    }

@Suppress("ObjectPropertyName")
private var _Timer10Select: ImageVector? = null
