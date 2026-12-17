package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DynamicFeed: ImageVector
    get() {
        if (_DynamicFeed != null) {
            return _DynamicFeed!!
        }
        _DynamicFeed = ImageVector.Builder(
            name = "DynamicFeed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 8f)
                horizontalLineTo(6f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3f)
                horizontalLineTo(10f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(12f)
                verticalLineTo(3f)
                close()
                moveToRelative(-2f, 8f)
                horizontalLineToRelative(-8f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(4f)
                close()
                moveTo(4f, 12f)
                horizontalLineTo(2f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _DynamicFeed!!
    }

@Suppress("ObjectPropertyName")
private var _DynamicFeed: ImageVector? = null
