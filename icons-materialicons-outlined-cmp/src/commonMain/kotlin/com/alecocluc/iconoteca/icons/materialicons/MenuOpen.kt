package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MenuOpen: ImageVector
    get() {
        if (_MenuOpen != null) {
            return _MenuOpen!!
        }
        _MenuOpen = ImageVector.Builder(
            name = "MenuOpen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 18f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(13f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                close()
                moveToRelative(18f, 9.59f)
                lineTo(17.42f, 12f)
                lineTo(21f, 8.41f)
                lineTo(19.59f, 7f)
                lineToRelative(-5f, 5f)
                lineToRelative(5f, 5f)
                lineTo(21f, 15.59f)
                close()
            }
        }.build()
        return _MenuOpen!!
    }

@Suppress("ObjectPropertyName")
private var _MenuOpen: ImageVector? = null
