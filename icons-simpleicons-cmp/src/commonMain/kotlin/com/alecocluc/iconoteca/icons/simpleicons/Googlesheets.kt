package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlesheets: ImageVector
    get() {
        if (_Googlesheets != null) {
            return _Googlesheets!!
        }
        _Googlesheets = ImageVector.Builder(
            name = "Googlesheets",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.318f, 12.545f)
                horizontalLineTo(7.91f)
                verticalLineToRelative(-1.909f)
                horizontalLineToRelative(3.41f)
                verticalLineToRelative(1.91f)
                close()
                moveTo(14.728f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(1.363f, 10.636f)
                horizontalLineToRelative(-3.41f)
                verticalLineToRelative(1.91f)
                horizontalLineToRelative(3.41f)
                verticalLineToRelative(-1.91f)
                close()
                moveToRelative(0f, 3.273f)
                horizontalLineToRelative(-3.41f)
                verticalLineToRelative(1.91f)
                horizontalLineToRelative(3.41f)
                verticalLineToRelative(-1.91f)
                close()
                moveTo(20.727f, 6.5f)
                verticalLineToRelative(15.864f)
                curveToRelative(0f, 0.904f, -0.732f, 1.636f, -1.636f, 1.636f)
                horizontalLineTo(4.909f)
                arcToRelative(1.636f, 1.636f, 0f, false, true, -1.636f, -1.636f)
                verticalLineTo(1.636f)
                curveTo(3.273f, 0.732f, 4.005f, 0f, 4.909f, 0f)
                horizontalLineToRelative(9.318f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(6.5f)
                close()
                moveToRelative(-3.273f, 2.773f)
                horizontalLineTo(6.545f)
                verticalLineToRelative(7.909f)
                horizontalLineToRelative(10.91f)
                verticalLineToRelative(-7.91f)
                close()
                moveToRelative(-6.136f, 4.636f)
                horizontalLineTo(7.91f)
                verticalLineToRelative(1.91f)
                horizontalLineToRelative(3.41f)
                verticalLineToRelative(-1.91f)
                close()
            }
        }.build()
        return _Googlesheets!!
    }

@Suppress("ObjectPropertyName")
private var _Googlesheets: ImageVector? = null
