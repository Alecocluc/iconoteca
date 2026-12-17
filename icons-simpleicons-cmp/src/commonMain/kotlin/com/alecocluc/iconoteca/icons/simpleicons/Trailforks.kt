package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Trailforks: ImageVector
    get() {
        if (_Trailforks != null) {
            return _Trailforks!!
        }
        _Trailforks = ImageVector.Builder(
            name = "Trailforks",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1.608f)
                lineTo(0f, 22.392f)
                horizontalLineToRelative(24f)
                close()
                moveToRelative(-1.292f, 5.698f)
                horizontalLineToRelative(2.584f)
                verticalLineToRelative(5.885f)
                lineToRelative(2.664f, 1.917f)
                verticalLineToRelative(5.587f)
                horizontalLineToRelative(-2.204f)
                verticalLineTo(16.05f)
                lineTo(12f, 14.788f)
                lineToRelative(-1.752f, 1.262f)
                verticalLineToRelative(4.645f)
                horizontalLineTo(8.044f)
                verticalLineToRelative(-5.587f)
                lineToRelative(2.664f, -1.917f)
                close()
            }
        }.build()
        return _Trailforks!!
    }

@Suppress("ObjectPropertyName")
private var _Trailforks: ImageVector? = null
