package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ViewWeek: ImageVector
    get() {
        if (_ViewWeek != null) {
            return _ViewWeek!!
        }
        _ViewWeek = ImageVector.Builder(
            name = "ViewWeek",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.33f, 20f)
                horizontalLineTo(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(5.33f)
                verticalLineToRelative(16f)
                close()
                moveTo(22f, 20f)
                verticalLineTo(4f)
                horizontalLineToRelative(-5.33f)
                verticalLineToRelative(16f)
                horizontalLineTo(22f)
                close()
                moveToRelative(-7.33f, 0f)
                verticalLineTo(4f)
                horizontalLineTo(9.33f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(5.34f)
                close()
            }
        }.build()
        return _ViewWeek!!
    }

@Suppress("ObjectPropertyName")
private var _ViewWeek: ImageVector? = null
