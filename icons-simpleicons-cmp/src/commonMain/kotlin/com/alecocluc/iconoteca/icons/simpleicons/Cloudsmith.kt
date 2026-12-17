package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cloudsmith: ImageVector
    get() {
        if (_Cloudsmith != null) {
            return _Cloudsmith!!
        }
        _Cloudsmith = ImageVector.Builder(
            name = "Cloudsmith",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 10.667f)
                verticalLineToRelative(2.667f)
                lineTo(13.333f, 24f)
                horizontalLineToRelative(-2.666f)
                lineTo(0f, 13.334f)
                verticalLineToRelative(-2.667f)
                lineTo(10.667f, 0f)
                horizontalLineToRelative(2.666f)
                lineTo(24f, 10.667f)
                close()
                moveToRelative(-12f, 6.869f)
                arcToRelative(5.535f, 5.535f, 0f, true, false, 0f, -11.07f)
                arcToRelative(5.535f, 5.535f, 0f, false, false, 0f, 11.07f)
                close()
            }
        }.build()
        return _Cloudsmith!!
    }

@Suppress("ObjectPropertyName")
private var _Cloudsmith: ImageVector? = null
