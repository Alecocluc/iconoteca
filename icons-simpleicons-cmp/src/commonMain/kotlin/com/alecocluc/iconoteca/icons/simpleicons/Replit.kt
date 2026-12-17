package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Replit: ImageVector
    get() {
        if (_Replit != null) {
            return _Replit!!
        }
        _Replit = ImageVector.Builder(
            name = "Replit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 1.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3.5f, 0f)
                horizontalLineToRelative(7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12f, 1.5f)
                verticalLineTo(8f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 6.5f)
                close()
                moveTo(12f, 8f)
                horizontalLineToRelative(8.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 22f, 9.5f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, 1.5f)
                horizontalLineTo(12f)
                close()
                moveTo(2f, 17.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3.5f, 16f)
                horizontalLineTo(12f)
                verticalLineToRelative(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 22.5f)
                close()
            }
        }.build()
        return _Replit!!
    }

@Suppress("ObjectPropertyName")
private var _Replit: ImageVector? = null
