package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Toggltrack: ImageVector
    get() {
        if (_Toggltrack != null) {
            return _Toggltrack!!
        }
        _Toggltrack = ImageVector.Builder(
            name = "Toggltrack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-0.883f, 4.322f)
                horizontalLineToRelative(1.766f)
                verticalLineToRelative(8.757f)
                horizontalLineToRelative(-1.766f)
                close()
                moveToRelative(-0.74f, 2.053f)
                verticalLineToRelative(1.789f)
                arcToRelative(4.448f, 4.448f, 0f, true, false, 3.247f, 0f)
                verticalLineTo(6.375f)
                arcToRelative(6.146f, 6.146f, 0f, true, true, -5.669f, 10.552f)
                arcToRelative(6.145f, 6.145f, 0f, false, true, 2.421f, -10.552f)
                close()
            }
        }.build()
        return _Toggltrack!!
    }

@Suppress("ObjectPropertyName")
private var _Toggltrack: ImageVector? = null
