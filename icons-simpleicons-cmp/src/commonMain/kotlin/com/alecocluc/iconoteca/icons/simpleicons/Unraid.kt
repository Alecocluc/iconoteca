package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Unraid: ImageVector
    get() {
        if (_Unraid != null) {
            return _Unraid!!
        }
        _Unraid = ImageVector.Builder(
            name = "Unraid",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.406f, 8.528f)
                horizontalLineToRelative(1.17f)
                verticalLineToRelative(6.926f)
                horizontalLineToRelative(-1.17f)
                close()
                moveTo(1.17f, 15.454f)
                horizontalLineTo(0f)
                verticalLineTo(8.528f)
                horizontalLineToRelative(1.17f)
                close()
                moveToRelative(4.534f, 0.828f)
                horizontalLineToRelative(1.17f)
                verticalLineToRelative(2.645f)
                horizontalLineToRelative(-1.17f)
                close()
                moveToRelative(-2.86f, -2.969f)
                horizontalLineToRelative(1.169f)
                verticalLineToRelative(4.282f)
                horizontalLineToRelative(-1.17f)
                close()
                moveToRelative(5.703f, 0f)
                horizontalLineToRelative(1.17f)
                verticalLineToRelative(4.282f)
                horizontalLineToRelative(-1.17f)
                close()
                moveTo(22.83f, 8.528f)
                horizontalLineTo(24f)
                verticalLineToRelative(6.926f)
                horizontalLineToRelative(-1.17f)
                close()
                moveToRelative(-4.534f, -0.81f)
                horizontalLineToRelative(-1.17f)
                verticalLineTo(5.073f)
                horizontalLineToRelative(1.17f)
                close()
                moveToRelative(2.86f, 2.95f)
                horizontalLineToRelative(-1.169f)
                verticalLineTo(6.406f)
                horizontalLineToRelative(1.17f)
                close()
                moveToRelative(-5.72f, 0f)
                horizontalLineToRelative(-1.17f)
                verticalLineTo(6.406f)
                horizontalLineToRelative(1.17f)
                close()
            }
        }.build()
        return _Unraid!!
    }

@Suppress("ObjectPropertyName")
private var _Unraid: ImageVector? = null
