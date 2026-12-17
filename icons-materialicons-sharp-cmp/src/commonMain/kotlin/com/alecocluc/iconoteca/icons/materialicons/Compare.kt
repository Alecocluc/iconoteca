package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Compare: ImageVector
    get() {
        if (_Compare != null) {
            return _Compare!!
        }
        _Compare = ImageVector.Builder(
            name = "Compare",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, 15f)
                horizontalLineTo(5f)
                lineToRelative(5f, -6f)
                verticalLineToRelative(6f)
                close()
                moveTo(21f, 3f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(13f)
                lineToRelative(-5f, -6f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(7f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _Compare!!
    }

@Suppress("ObjectPropertyName")
private var _Compare: ImageVector? = null
