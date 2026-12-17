package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Retool: ImageVector
    get() {
        if (_Retool != null) {
            return _Retool!!
        }
        _Retool = ImageVector.Builder(
            name = "Retool",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 2.2f)
                arcTo(2.2f, 2.2f, 0f, false, true, 2.2f, 0f)
                horizontalLineToRelative(8.6f)
                arcTo(2.2f, 2.2f, 0f, false, true, 13f, 2.2f)
                verticalLineToRelative(1.7f)
                arcTo(1.1f, 1.1f, 0f, false, true, 11.9f, 5f)
                horizontalLineTo(1.1f)
                arcTo(1.1f, 1.1f, 0f, false, true, 0f, 3.9f)
                verticalLineTo(2.2f)
                close()
                moveToRelative(0f, 6.9f)
                arcTo(1.1f, 1.1f, 0f, false, true, 1.1f, 8f)
                horizontalLineToRelative(20.7f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, 2.2f, 2.2f)
                verticalLineToRelative(5.7f)
                arcToRelative(1.1f, 1.1f, 0f, false, true, -1.1f, 1.1f)
                horizontalLineTo(2.2f)
                arcTo(2.2f, 2.2f, 0f, false, true, 0f, 14.8f)
                verticalLineTo(9.1f)
                close()
                moveToRelative(11f, 12f)
                arcToRelative(1.1f, 1.1f, 0f, false, true, 1.1f, -1.1f)
                horizontalLineToRelative(10.8f)
                arcToRelative(1.1f, 1.1f, 0f, false, true, 1.1f, 1.1f)
                verticalLineToRelative(0.7f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.2f, 2.2f)
                horizontalLineToRelative(-8.6f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.2f, -2.2f)
                verticalLineToRelative(-0.7f)
                close()
            }
        }.build()
        return _Retool!!
    }

@Suppress("ObjectPropertyName")
private var _Retool: ImageVector? = null
