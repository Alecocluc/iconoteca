package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Futurelearn: ImageVector
    get() {
        if (_Futurelearn != null) {
            return _Futurelearn!!
        }
        _Futurelearn = ImageVector.Builder(
            name = "Futurelearn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.081f, 0.61f)
                verticalLineToRelative(7.566f)
                horizontalLineToRelative(-7.223f)
                verticalLineToRelative(6.661f)
                horizontalLineTo(7.566f)
                verticalLineToRelative(6.634f)
                horizontalLineTo(0f)
                verticalLineToRelative(1.92f)
                horizontalLineToRelative(9.471f)
                verticalLineToRelative(-6.649f)
                horizontalLineToRelative(7.306f)
                verticalLineToRelative(-6.66f)
                horizontalLineTo(24f)
                verticalLineTo(0.61f)
                close()
            }
        }.build()
        return _Futurelearn!!
    }

@Suppress("ObjectPropertyName")
private var _Futurelearn: ImageVector? = null
