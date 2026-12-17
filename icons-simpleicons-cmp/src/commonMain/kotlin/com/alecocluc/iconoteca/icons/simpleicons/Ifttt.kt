package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ifttt: ImageVector
    get() {
        if (_Ifttt != null) {
            return _Ifttt!!
        }
        _Ifttt = ImageVector.Builder(
            name = "Ifttt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 8.82f)
                horizontalLineToRelative(2.024f)
                verticalLineToRelative(6.36f)
                horizontalLineTo(0f)
                close()
                moveToRelative(11.566f, 0f)
                horizontalLineToRelative(-3.47f)
                verticalLineToRelative(2.024f)
                horizontalLineToRelative(1.446f)
                verticalLineToRelative(4.337f)
                horizontalLineToRelative(2.024f)
                verticalLineToRelative(-4.337f)
                horizontalLineToRelative(1.446f)
                verticalLineTo(8.82f)
                close()
                moveToRelative(5.494f, 0f)
                horizontalLineToRelative(-3.47f)
                verticalLineToRelative(2.024f)
                horizontalLineToRelative(1.446f)
                verticalLineToRelative(4.337f)
                horizontalLineToRelative(2.024f)
                verticalLineToRelative(-4.337f)
                horizontalLineToRelative(1.446f)
                verticalLineTo(8.82f)
                close()
                moveToRelative(5.494f, 0f)
                horizontalLineToRelative(-3.47f)
                verticalLineToRelative(2.024f)
                horizontalLineToRelative(1.446f)
                verticalLineToRelative(4.337f)
                horizontalLineToRelative(2.024f)
                verticalLineToRelative(-4.337f)
                horizontalLineTo(24f)
                verticalLineTo(8.82f)
                close()
                moveTo(7.518f, 10.843f)
                verticalLineTo(8.82f)
                horizontalLineTo(2.892f)
                verticalLineToRelative(6.36f)
                horizontalLineToRelative(2.024f)
                verticalLineToRelative(-1.734f)
                horizontalLineTo(6.65f)
                verticalLineToRelative(-2.024f)
                horizontalLineTo(4.916f)
                verticalLineToRelative(-0.578f)
                close()
            }
        }.build()
        return _Ifttt!!
    }

@Suppress("ObjectPropertyName")
private var _Ifttt: ImageVector? = null
