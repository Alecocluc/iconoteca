package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vivint: ImageVector
    get() {
        if (_Vivint != null) {
            return _Vivint!!
        }
        _Vivint = ImageVector.Builder(
            name = "Vivint",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.102f, 2.04f)
                arcToRelative(0.81f, 0.81f, 0f, false, false, -0.553f, 0.218f)
                lineTo(0.514f, 9.756f)
                arcTo(1.62f, 1.62f, 0f, false, false, 0f, 10.939f)
                verticalLineTo(21.15f)
                curveToRelative(0f, 0.447f, 0.362f, 0.81f, 0.809f, 0.81f)
                horizontalLineToRelative(16.584f)
                arcToRelative(0.81f, 0.81f, 0f, false, false, 0.808f, -0.81f)
                verticalLineTo(10.94f)
                arcToRelative(1.62f, 1.62f, 0f, false, false, -0.514f, -1.184f)
                lineToRelative(-8.035f, -7.5f)
                arcToRelative(0.804f, 0.804f, 0f, false, false, -0.55f, -0.217f)
                close()
                moveToRelative(0f, 4.964f)
                lineToRelative(5.252f, 4.904f)
                verticalLineToRelative(6.203f)
                horizontalLineTo(3.848f)
                verticalLineToRelative(-6.203f)
                lineToRelative(5.254f, -4.904f)
                close()
                moveTo(21.648f, 17.35f)
                arcToRelative(2.305f, 2.305f, 0f, false, false, -2.26f, 2.304f)
                arcToRelative(2.305f, 2.305f, 0f, false, false, 2.307f, 2.307f)
                arcTo(2.305f, 2.305f, 0f, false, false, 24f, 19.654f)
                arcToRelative(2.305f, 2.305f, 0f, false, false, -2.305f, -2.304f)
                arcToRelative(2.305f, 2.305f, 0f, false, false, -0.047f, 0f)
                close()
            }
        }.build()
        return _Vivint!!
    }

@Suppress("ObjectPropertyName")
private var _Vivint: ImageVector? = null
