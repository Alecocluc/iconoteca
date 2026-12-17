package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Helpscout: ImageVector
    get() {
        if (_Helpscout != null) {
            return _Helpscout!!
        }
        _Helpscout = ImageVector.Builder(
            name = "Helpscout",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.497f, 14.044f)
                lineToRelative(7.022f, -7.021f)
                arcToRelative(4.946f, 4.946f, 0f, false, false, 1.474f, -3.526f)
                arcTo(4.99f, 4.99f, 0f, false, false, 10.563f, 0f)
                lineTo(3.54f, 7.024f)
                arcToRelative(4.945f, 4.945f, 0f, false, false, -1.473f, 3.525f)
                curveToRelative(0f, 1.373f, 0.55f, 2.6f, 1.43f, 3.496f)
                close()
                moveToRelative(17.007f, -4.103f)
                lineToRelative(-7.023f, 7.022f)
                arcToRelative(4.946f, 4.946f, 0f, false, false, -1.473f, 3.525f)
                curveToRelative(0f, 1.36f, 0.55f, 2.601f, 1.43f, 3.497f)
                lineToRelative(7.022f, -7.022f)
                arcToRelative(4.943f, 4.943f, 0f, false, false, 1.474f, -3.526f)
                curveToRelative(0f, -1.373f, -0.55f, -2.6f, -1.43f, -3.496f)
                close()
                moveToRelative(-0.044f, -2.904f)
                arcToRelative(4.944f, 4.944f, 0f, false, false, 1.474f, -3.525f)
                curveToRelative(0f, -1.36f, -0.55f, -2.6f, -1.43f, -3.497f)
                lineTo(3.54f, 16.965f)
                arcTo(4.986f, 4.986f, 0f, false, false, 3.497f, 24f)
                close()
            }
        }.build()
        return _Helpscout!!
    }

@Suppress("ObjectPropertyName")
private var _Helpscout: ImageVector? = null
