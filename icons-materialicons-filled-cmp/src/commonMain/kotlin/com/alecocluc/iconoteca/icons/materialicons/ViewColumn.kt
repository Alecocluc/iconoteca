package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ViewColumn: ImageVector
    get() {
        if (_ViewColumn != null) {
            return _ViewColumn!!
        }
        _ViewColumn = ImageVector.Builder(
            name = "ViewColumn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.67f, 5f)
                verticalLineToRelative(14f)
                horizontalLineTo(9.33f)
                verticalLineTo(5f)
                horizontalLineToRelative(5.34f)
                close()
                moveToRelative(1f, 14f)
                horizontalLineTo(21f)
                verticalLineTo(5f)
                horizontalLineToRelative(-5.33f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(-7.34f, 0f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(5.33f)
                close()
            }
        }.build()
        return _ViewColumn!!
    }

@Suppress("ObjectPropertyName")
private var _ViewColumn: ImageVector? = null
