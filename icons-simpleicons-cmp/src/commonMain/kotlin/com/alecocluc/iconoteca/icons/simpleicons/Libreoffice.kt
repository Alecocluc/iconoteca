package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Libreoffice: ImageVector
    get() {
        if (_Libreoffice != null) {
            return _Libreoffice!!
        }
        _Libreoffice = ImageVector.Builder(
            name = "Libreoffice",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.365f, 0f)
                arcToRelative(0.597f, 0.597f, 0f, false, false, -0.555f, 0.352f)
                arcToRelative(0.582f, 0.582f, 0f, false, false, 0.128f, 0.635f)
                lineToRelative(4.985f, 4.996f)
                arcToRelative(0.605f, 0.605f, 0f, false, false, 0.635f, 0.133f)
                arcToRelative(0.59f, 0.59f, 0f, false, false, 0.363f, -0.53f)
                verticalLineTo(0.577f)
                arcTo(0.605f, 0.605f, 0f, false, false, 21.335f, 0f)
                close()
                moveTo(2.661f, 0f)
                arcToRelative(0.59f, 0.59f, 0f, false, false, -0.582f, 0.59f)
                verticalLineToRelative(22.82f)
                arcToRelative(0.59f, 0.59f, 0f, false, false, 0.582f, 0.59f)
                horizontalLineToRelative(18.67f)
                arcToRelative(0.59f, 0.59f, 0f, false, false, 0.59f, -0.59f)
                verticalLineTo(8.716f)
                arcToRelative(0.59f, 0.59f, 0f, false, false, -0.17f, -0.42f)
                lineTo(13.674f, 0.182f)
                arcToRelative(0.59f, 0.59f, 0f, false, false, -0.42f, -0.181f)
                close()
                moveToRelative(0.59f, 1.184f)
                horizontalLineToRelative(9.754f)
                lineToRelative(7.733f, 7.77f)
                verticalLineToRelative(13.863f)
                horizontalLineTo(3.251f)
                close()
            }
        }.build()
        return _Libreoffice!!
    }

@Suppress("ObjectPropertyName")
private var _Libreoffice: ImageVector? = null
