package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tinygrad: ImageVector
    get() {
        if (_Tinygrad != null) {
            return _Tinygrad!!
        }
        _Tinygrad = ImageVector.Builder(
            name = "Tinygrad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.846f, 7.385f)
                verticalLineTo(9.23f)
                horizontalLineTo(0f)
                verticalLineToRelative(1.846f)
                horizontalLineToRelative(1.846f)
                verticalLineToRelative(3.692f)
                horizontalLineToRelative(3.692f)
                verticalLineToRelative(-1.846f)
                horizontalLineTo(3.692f)
                verticalLineToRelative(-1.846f)
                horizontalLineToRelative(1.846f)
                verticalLineTo(9.23f)
                horizontalLineTo(3.692f)
                verticalLineTo(7.385f)
                close()
                moveToRelative(5.539f, 0f)
                verticalLineTo(9.23f)
                horizontalLineTo(9.23f)
                verticalLineTo(7.385f)
                close()
                moveToRelative(3.692f, 1.846f)
                verticalLineToRelative(5.538f)
                horizontalLineToRelative(1.846f)
                verticalLineToRelative(-3.692f)
                horizontalLineToRelative(1.846f)
                verticalLineTo(9.23f)
                horizontalLineToRelative(-1.846f)
                close()
                moveToRelative(3.692f, 1.846f)
                verticalLineToRelative(3.692f)
                horizontalLineToRelative(1.846f)
                verticalLineToRelative(-3.692f)
                close()
                moveToRelative(3.693f, -1.846f)
                verticalLineToRelative(3.692f)
                horizontalLineToRelative(3.692f)
                verticalLineToRelative(1.846f)
                horizontalLineTo(24f)
                verticalLineTo(9.231f)
                horizontalLineToRelative(-1.846f)
                verticalLineToRelative(1.846f)
                horizontalLineToRelative(-1.846f)
                verticalLineTo(9.23f)
                close()
                moveToRelative(3.692f, 5.538f)
                horizontalLineToRelative(-3.692f)
                verticalLineToRelative(1.846f)
                horizontalLineToRelative(3.692f)
                close()
                moveToRelative(-14.77f, -3.692f)
                verticalLineToRelative(3.692f)
                horizontalLineToRelative(1.847f)
                verticalLineToRelative(-3.692f)
                close()
            }
        }.build()
        return _Tinygrad!!
    }

@Suppress("ObjectPropertyName")
private var _Tinygrad: ImageVector? = null
