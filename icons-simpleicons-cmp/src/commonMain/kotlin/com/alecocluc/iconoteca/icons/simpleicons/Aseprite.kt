package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Aseprite: ImageVector
    get() {
        if (_Aseprite != null) {
            return _Aseprite!!
        }
        _Aseprite = ImageVector.Builder(
            name = "Aseprite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.006f, 0f)
                verticalLineToRelative(1.6f)
                horizontalLineToRelative(15.988f)
                verticalLineTo(0f)
                close()
                moveToRelative(15.988f, 1.6f)
                verticalLineToRelative(1.6f)
                horizontalLineToRelative(1.6f)
                verticalLineTo(1.6f)
                close()
                moveToRelative(1.6f, 1.6f)
                verticalLineToRelative(14.4f)
                horizontalLineToRelative(-1.6f)
                verticalLineToRelative(1.6f)
                horizontalLineTo(4.006f)
                verticalLineToRelative(-1.6f)
                horizontalLineToRelative(-1.6f)
                verticalLineTo(3.2f)
                horizontalLineTo(0.809f)
                verticalLineToRelative(17.6f)
                horizontalLineToRelative(1.599f)
                verticalLineToRelative(1.6f)
                horizontalLineToRelative(1.599f)
                verticalLineTo(24f)
                horizontalLineToRelative(15.988f)
                verticalLineToRelative(-1.6f)
                horizontalLineToRelative(1.6f)
                verticalLineToRelative(-1.6f)
                horizontalLineToRelative(1.598f)
                verticalLineTo(3.2f)
                close()
                moveToRelative(-19.187f, 0f)
                horizontalLineToRelative(1.599f)
                verticalLineTo(1.6f)
                horizontalLineToRelative(-1.6f)
                close()
                moveToRelative(4.796f, 3.2f)
                verticalLineToRelative(6.4f)
                horizontalLineToRelative(1.6f)
                verticalLineTo(6.4f)
                close()
                moveToRelative(7.995f, 0f)
                verticalLineToRelative(6.4f)
                horizontalLineToRelative(1.599f)
                verticalLineTo(6.4f)
                close()
            }
        }.build()
        return _Aseprite!!
    }

@Suppress("ObjectPropertyName")
private var _Aseprite: ImageVector? = null
