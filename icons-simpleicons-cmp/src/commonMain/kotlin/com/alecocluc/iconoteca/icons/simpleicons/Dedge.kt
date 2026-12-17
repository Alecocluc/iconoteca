package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dedge: ImageVector
    get() {
        if (_Dedge != null) {
            return _Dedge!!
        }
        _Dedge = ImageVector.Builder(
            name = "Dedge",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.986f, 0f)
                verticalLineToRelative(8.338f)
                curveTo(16.09f, 2.93f, 7.61f, 2.8f, 3.74f, 8.733f)
                curveTo(-0.523f, 15.27f, 4.191f, 23.99f, 11.996f, 24f)
                horizontalLineToRelative(0.001f)
                curveToRelative(5.447f, -0.003f, 9.872f, -4.43f, 9.87f, -9.877f)
                verticalLineTo(0f)
                close()
                moveToRelative(-7.99f, 6.14f)
                arcToRelative(8.004f, 8.004f, 0f, false, true, 7.99f, 7.988f)
                arcToRelative(7.986f, 7.986f, 0f, false, true, -4.93f, 7.381f)
                arcToRelative(7.986f, 7.986f, 0f, false, true, -8.707f, -1.73f)
                arcToRelative(7.985f, 7.985f, 0f, false, true, -1.733f, -8.707f)
                arcToRelative(7.986f, 7.986f, 0f, false, true, 7.38f, -4.932f)
                close()
            }
        }.build()
        return _Dedge!!
    }

@Suppress("ObjectPropertyName")
private var _Dedge: ImageVector? = null
