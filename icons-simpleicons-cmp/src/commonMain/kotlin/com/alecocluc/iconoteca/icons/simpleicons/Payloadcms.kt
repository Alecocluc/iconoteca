package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Payloadcms: ImageVector
    get() {
        if (_Payloadcms != null) {
            return _Payloadcms!!
        }
        _Payloadcms = ImageVector.Builder(
            name = "Payloadcms",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.068f, 0f)
                lineTo(22.08f, 6.625f)
                verticalLineToRelative(12.573f)
                lineTo(13.787f, 24f)
                verticalLineTo(11.427f)
                lineTo(2.769f, 4.808f)
                lineTo(11.068f, 0f)
                close()
                moveTo(1.92f, 18.302f)
                lineToRelative(8.31f, -4.812f)
                verticalLineToRelative(9.812f)
                lineToRelative(-8.31f, -5f)
                close()
            }
        }.build()
        return _Payloadcms!!
    }

@Suppress("ObjectPropertyName")
private var _Payloadcms: ImageVector? = null
