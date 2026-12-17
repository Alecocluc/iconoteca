package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.HorizontalDistribute: ImageVector
    get() {
        if (_HorizontalDistribute != null) {
            return _HorizontalDistribute!!
        }
        _HorizontalDistribute = ImageVector.Builder(
            name = "HorizontalDistribute",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 22f)
                horizontalLineTo(2f)
                verticalLineTo(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(20f)
                close()
                moveTo(22f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(2f)
                verticalLineTo(2f)
                close()
                moveToRelative(-8.5f, 5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(3f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _HorizontalDistribute!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalDistribute: ImageVector? = null
