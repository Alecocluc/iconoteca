package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Containerd: ImageVector
    get() {
        if (_Containerd != null) {
            return _Containerd!!
        }
        _Containerd = ImageVector.Builder(
            name = "Containerd",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.629f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(20.37f)
                verticalLineTo(0f)
                close()
                moveTo(17.59f, 21.208f)
                horizontalLineTo(6.421f)
                verticalLineTo(10.604f)
                horizontalLineToRelative(7.812f)
                verticalLineTo(6.692f)
                horizontalLineToRelative(3.346f)
                verticalLineToRelative(14.516f)
                close()
                moveToRelative(-7.823f, -7.812f)
                horizontalLineToRelative(4.466f)
                verticalLineToRelative(5.02f)
                horizontalLineTo(9.767f)
                close()
            }
        }.build()
        return _Containerd!!
    }

@Suppress("ObjectPropertyName")
private var _Containerd: ImageVector? = null
