package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zig: ImageVector
    get() {
        if (_Zig != null) {
            return _Zig!!
        }
        _Zig = ImageVector.Builder(
            name = "Zig",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.53f, 1.02f)
                lineToRelative(-7.686f, 3.45f)
                horizontalLineToRelative(-7.06f)
                lineToRelative(-2.98f, 3.452f)
                horizontalLineToRelative(7.173f)
                lineTo(0.47f, 22.98f)
                lineToRelative(7.681f, -3.607f)
                horizontalLineToRelative(7.065f)
                verticalLineToRelative(-0.002f)
                lineToRelative(2.978f, -3.45f)
                lineToRelative(-7.148f, -0.001f)
                lineToRelative(12.482f, -14.9f)
                close()
                moveTo(0f, 4.47f)
                verticalLineToRelative(14.901f)
                horizontalLineToRelative(1.883f)
                lineToRelative(2.98f, -3.45f)
                horizontalLineTo(3.451f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(0.942f)
                lineToRelative(2.824f, -3.45f)
                horizontalLineTo(0f)
                close()
                moveToRelative(22.117f, 0f)
                lineToRelative(-2.98f, 3.608f)
                horizontalLineToRelative(1.412f)
                verticalLineToRelative(7.844f)
                horizontalLineToRelative(-0.942f)
                lineToRelative(-2.98f, 3.45f)
                horizontalLineTo(24f)
                verticalLineTo(4.47f)
                horizontalLineToRelative(-1.883f)
                close()
            }
        }.build()
        return _Zig!!
    }

@Suppress("ObjectPropertyName")
private var _Zig: ImageVector? = null
