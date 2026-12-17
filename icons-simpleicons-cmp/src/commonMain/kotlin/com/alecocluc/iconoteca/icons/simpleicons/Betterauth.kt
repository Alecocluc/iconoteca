package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Betterauth: ImageVector
    get() {
        if (_Betterauth != null) {
            return _Betterauth!!
        }
        _Betterauth = ImageVector.Builder(
            name = "Betterauth",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 3.39f)
                verticalLineToRelative(17.22f)
                horizontalLineToRelative(5.783f)
                verticalLineTo(15.06f)
                horizontalLineToRelative(6.434f)
                verticalLineTo(8.939f)
                horizontalLineTo(5.783f)
                verticalLineTo(3.39f)
                close()
                moveTo(12.217f, 8.94f)
                horizontalLineToRelative(5.638f)
                verticalLineToRelative(6.122f)
                horizontalLineToRelative(-5.638f)
                verticalLineToRelative(5.548f)
                horizontalLineTo(24f)
                verticalLineTo(3.391f)
                horizontalLineTo(12.217f)
                close()
            }
        }.build()
        return _Betterauth!!
    }

@Suppress("ObjectPropertyName")
private var _Betterauth: ImageVector? = null
