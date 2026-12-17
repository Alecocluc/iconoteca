package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googledocs: ImageVector
    get() {
        if (_Googledocs != null) {
            return _Googledocs!!
        }
        _Googledocs = ImageVector.Builder(
            name = "Googledocs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.727f, 6.727f)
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
                moveToRelative(-0.545f, 10.455f)
                horizontalLineTo(7.09f)
                verticalLineToRelative(-1.364f)
                horizontalLineToRelative(7.09f)
                verticalLineToRelative(1.364f)
                close()
                moveToRelative(2.727f, -3.273f)
                horizontalLineTo(7.091f)
                verticalLineToRelative(-1.364f)
                horizontalLineToRelative(9.818f)
                verticalLineToRelative(1.364f)
                close()
                moveToRelative(0f, -3.273f)
                horizontalLineTo(7.091f)
                verticalLineTo(9.273f)
                horizontalLineToRelative(9.818f)
                verticalLineToRelative(1.363f)
                close()
                moveTo(14.727f, 6f)
                horizontalLineToRelative(6f)
                lineToRelative(-6f, -6f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _Googledocs!!
    }

@Suppress("ObjectPropertyName")
private var _Googledocs: ImageVector? = null
