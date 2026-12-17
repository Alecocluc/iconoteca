package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhonelinkErase: ImageVector
    get() {
        if (_PhonelinkErase != null) {
            return _PhonelinkErase!!
        }
        _PhonelinkErase = ImageVector.Builder(
            name = "PhonelinkErase",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13f, 8.2f)
                lineToRelative(-1f, -1f)
                lineToRelative(-4f, 4f)
                lineToRelative(-4f, -4f)
                lineToRelative(-1f, 1f)
                lineToRelative(4f, 4f)
                lineToRelative(-4f, 4f)
                lineToRelative(1f, 1f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                lineToRelative(1f, -1f)
                lineToRelative(-4f, -4f)
                lineToRelative(4f, -4f)
                close()
                moveTo(21f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(16f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineTo(7f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(14f)
                verticalLineTo(1f)
                close()
            }
        }.build()
        return _PhonelinkErase!!
    }

@Suppress("ObjectPropertyName")
private var _PhonelinkErase: ImageVector? = null
