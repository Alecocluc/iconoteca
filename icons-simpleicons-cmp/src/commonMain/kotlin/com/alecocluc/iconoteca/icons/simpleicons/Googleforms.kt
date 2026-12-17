package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googleforms: ImageVector
    get() {
        if (_Googleforms != null) {
            return _Googleforms!!
        }
        _Googleforms = ImageVector.Builder(
            name = "Googleforms",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.727f, 6f)
                horizontalLineToRelative(6f)
                lineToRelative(-6f, -6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(0f, 0.727f)
                horizontalLineTo(14f)
                verticalLineTo(0f)
                horizontalLineTo(4.91f)
                curveToRelative(-0.905f, 0f, -1.637f, 0.732f, -1.637f, 1.636f)
                verticalLineToRelative(20.728f)
                curveToRelative(0f, 0.904f, 0.732f, 1.636f, 1.636f, 1.636f)
                horizontalLineToRelative(14.182f)
                curveToRelative(0.904f, 0f, 1.636f, -0.732f, 1.636f, -1.636f)
                verticalLineTo(6.727f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(7.91f, 17.318f)
                arcToRelative(0.819f, 0.819f, 0f, true, true, 0.001f, -1.638f)
                arcToRelative(0.819f, 0.819f, 0f, false, true, 0f, 1.638f)
                close()
                moveToRelative(0f, -3.273f)
                arcToRelative(0.819f, 0.819f, 0f, true, true, 0.001f, -1.637f)
                arcToRelative(0.819f, 0.819f, 0f, false, true, 0f, 1.637f)
                close()
                moveToRelative(0f, -3.272f)
                arcToRelative(0.819f, 0.819f, 0f, true, true, 0.001f, -1.638f)
                arcToRelative(0.819f, 0.819f, 0f, false, true, 0f, 1.638f)
                close()
                moveToRelative(9f, 6.409f)
                horizontalLineToRelative(-6.818f)
                verticalLineToRelative(-1.364f)
                horizontalLineToRelative(6.818f)
                verticalLineToRelative(1.364f)
                close()
                moveToRelative(0f, -3.273f)
                horizontalLineToRelative(-6.818f)
                verticalLineToRelative(-1.364f)
                horizontalLineToRelative(6.818f)
                verticalLineToRelative(1.364f)
                close()
                moveToRelative(0f, -3.273f)
                horizontalLineToRelative(-6.818f)
                verticalLineTo(9.273f)
                horizontalLineToRelative(6.818f)
                verticalLineToRelative(1.363f)
                close()
            }
        }.build()
        return _Googleforms!!
    }

@Suppress("ObjectPropertyName")
private var _Googleforms: ImageVector? = null
