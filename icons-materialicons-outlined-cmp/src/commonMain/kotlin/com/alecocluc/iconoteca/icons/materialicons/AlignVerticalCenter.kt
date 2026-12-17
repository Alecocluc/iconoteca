package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AlignVerticalCenter: ImageVector
    get() {
        if (_AlignVerticalCenter != null) {
            return _AlignVerticalCenter!!
        }
        _AlignVerticalCenter = ImageVector.Builder(
            name = "AlignVerticalCenter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 11f)
                horizontalLineToRelative(-5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(8f)
                horizontalLineTo(1.84f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _AlignVerticalCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignVerticalCenter: ImageVector? = null
