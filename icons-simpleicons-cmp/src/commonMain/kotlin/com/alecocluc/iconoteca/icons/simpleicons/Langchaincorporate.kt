package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Langchaincorporate: ImageVector
    get() {
        if (_Langchaincorporate != null) {
            return _Langchaincorporate!!
        }
        _Langchaincorporate = ImageVector.Builder(
            name = "Langchaincorporate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.53f, 15.975f)
                arcToRelative(7.53f, 7.53f, 0f, false, false, 2.206f, -5.325f)
                arcTo(7.54f, 7.54f, 0f, false, false, 7.53f, 5.325f)
                lineTo(2.205f, 0f)
                arcTo(7.54f, 7.54f, 0f, false, false, 0f, 5.325f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, 2.205f, 5.325f)
                close()
                moveToRelative(11.144f, 0.493f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, -5.325f, -2.206f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, -5.325f, 2.206f)
                lineToRelative(5.325f, 5.325f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, 5.325f, 2.205f)
                arcTo(7.54f, 7.54f, 0f, false, false, 24f, 21.793f)
                close()
                moveTo(2.219f, 21.78f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, 5.325f, 2.205f)
                verticalLineToRelative(-7.53f)
                horizontalLineTo(0.014f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, 2.205f, 5.325f)
                moveTo(20.73f, 8.595f)
                arcToRelative(7.53f, 7.53f, 0f, false, false, -5.327f, -2.206f)
                arcToRelative(7.53f, 7.53f, 0f, false, false, -5.325f, 2.207f)
                lineToRelative(5.325f, 5.325f)
                close()
            }
        }.build()
        return _Langchaincorporate!!
    }

@Suppress("ObjectPropertyName")
private var _Langchaincorporate: ImageVector? = null
