package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AlignHorizontalCenter: ImageVector
    get() {
        if (_AlignHorizontalCenter != null) {
            return _AlignHorizontalCenter!!
        }
        _AlignHorizontalCenter = ImageVector.Builder(
            name = "AlignHorizontalCenter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-4f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _AlignHorizontalCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalCenter: ImageVector? = null
