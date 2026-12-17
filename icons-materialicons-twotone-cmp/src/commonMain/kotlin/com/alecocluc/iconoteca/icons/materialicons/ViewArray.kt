package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ViewArray: ImageVector
    get() {
        if (_ViewArray != null) {
            return _ViewArray!!
        }
        _ViewArray = ImageVector.Builder(
            name = "ViewArray",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 7f)
                verticalLineToRelative(10f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(6f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                close()
                moveToRelative(-4f, 0f)
                horizontalLineTo(7f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(10f)
                verticalLineTo(5f)
                close()
                moveTo(6f, 5f)
                horizontalLineTo(3f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _ViewArray!!
    }

@Suppress("ObjectPropertyName")
private var _ViewArray: ImageVector? = null
