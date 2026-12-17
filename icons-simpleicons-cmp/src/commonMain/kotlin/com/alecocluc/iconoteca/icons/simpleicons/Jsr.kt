package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Jsr: ImageVector
    get() {
        if (_Jsr != null) {
            return _Jsr!!
        }
        _Jsr = ImageVector.Builder(
            name = "Jsr",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.692f, 5.538f)
                verticalLineToRelative(3.693f)
                horizontalLineTo(0f)
                verticalLineToRelative(7.384f)
                horizontalLineToRelative(7.385f)
                verticalLineToRelative(1.847f)
                horizontalLineToRelative(12.923f)
                verticalLineToRelative(-3.693f)
                horizontalLineTo(24f)
                verticalLineTo(7.385f)
                horizontalLineToRelative(-7.385f)
                verticalLineTo(5.538f)
                close()
                moveToRelative(1.846f, 1.847f)
                horizontalLineToRelative(1.847f)
                verticalLineToRelative(7.384f)
                horizontalLineTo(1.846f)
                verticalLineToRelative(-3.692f)
                horizontalLineToRelative(1.846f)
                verticalLineToRelative(1.846f)
                horizontalLineToRelative(1.846f)
                close()
                moveToRelative(3.693f, 0f)
                horizontalLineToRelative(5.538f)
                verticalLineTo(9.23f)
                horizontalLineToRelative(-3.692f)
                verticalLineToRelative(1.846f)
                horizontalLineToRelative(3.692f)
                verticalLineToRelative(5.538f)
                horizontalLineTo(9.231f)
                verticalLineTo(14.77f)
                horizontalLineToRelative(3.692f)
                verticalLineToRelative(-1.846f)
                horizontalLineTo(9.231f)
                close()
                moveToRelative(7.384f, 1.846f)
                horizontalLineToRelative(5.539f)
                verticalLineToRelative(3.692f)
                horizontalLineToRelative(-1.846f)
                verticalLineToRelative(-1.846f)
                horizontalLineToRelative(-1.846f)
                verticalLineToRelative(5.538f)
                horizontalLineToRelative(-1.847f)
                close()
            }
        }.build()
        return _Jsr!!
    }

@Suppress("ObjectPropertyName")
private var _Jsr: ImageVector? = null
