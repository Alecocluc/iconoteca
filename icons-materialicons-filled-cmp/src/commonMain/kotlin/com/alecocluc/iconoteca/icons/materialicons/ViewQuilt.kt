package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ViewQuilt: ImageVector
    get() {
        if (_ViewQuilt != null) {
            return _ViewQuilt!!
        }
        _ViewQuilt = ImageVector.Builder(
            name = "ViewQuilt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(9.33f)
                verticalLineTo(5f)
                horizontalLineTo(21f)
                close()
                moveToRelative(-6.33f, 14f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(9.33f)
                verticalLineTo(19f)
                horizontalLineToRelative(5.34f)
                close()
                moveToRelative(1f, -6.5f)
                verticalLineTo(19f)
                horizontalLineTo(21f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(-5.33f)
                close()
                moveTo(8.33f, 19f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(5.33f)
                close()
            }
        }.build()
        return _ViewQuilt!!
    }

@Suppress("ObjectPropertyName")
private var _ViewQuilt: ImageVector? = null
