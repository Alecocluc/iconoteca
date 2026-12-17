package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Puppet: ImageVector
    get() {
        if (_Puppet != null) {
            return _Puppet!!
        }
        _Puppet = ImageVector.Builder(
            name = "Puppet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.984f, 21.611f)
                horizontalLineTo(6.595f)
                verticalLineToRelative(-2.388f)
                horizontalLineToRelative(2.39f)
                close()
                moveTo(6.595f, 2.39f)
                horizontalLineToRelative(2.39f)
                verticalLineToRelative(2.388f)
                horizontalLineToRelative(-2.39f)
                close()
                moveToRelative(13.198f, 6.028f)
                horizontalLineToRelative(-5.48f)
                lineToRelative(0.001f, -0.002f)
                lineToRelative(-2.941f, -2.941f)
                verticalLineTo(0f)
                horizontalLineTo(4.207f)
                verticalLineToRelative(7.166f)
                horizontalLineToRelative(5.48f)
                lineToRelative(2.938f, 2.938f)
                lineToRelative(0.002f, -0.001f)
                verticalLineToRelative(3.794f)
                lineToRelative(-0.003f, -0.003f)
                lineToRelative(-2.94f, 2.94f)
                horizontalLineTo(4.207f)
                verticalLineTo(24f)
                horizontalLineToRelative(7.166f)
                verticalLineToRelative(-5.477f)
                lineToRelative(2.94f, -2.94f)
                horizontalLineToRelative(5.48f)
                verticalLineTo(8.417f)
            }
        }.build()
        return _Puppet!!
    }

@Suppress("ObjectPropertyName")
private var _Puppet: ImageVector? = null
