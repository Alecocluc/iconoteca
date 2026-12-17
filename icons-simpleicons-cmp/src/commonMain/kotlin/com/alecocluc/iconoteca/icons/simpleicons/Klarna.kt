package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Klarna: ImageVector
    get() {
        if (_Klarna != null) {
            return _Klarna!!
        }
        _Klarna = ImageVector.Builder(
            name = "Klarna",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.592f, 2f)
                verticalLineToRelative(20f)
                horizontalLineTo(0f)
                verticalLineTo(2f)
                horizontalLineToRelative(4.592f)
                close()
                moveToRelative(11.46f, 0f)
                curveToRelative(0f, 4.194f, -1.583f, 8.105f, -4.415f, 11.068f)
                lineToRelative(-0.278f, 0.283f)
                lineTo(17.702f, 22f)
                horizontalLineToRelative(-5.668f)
                lineToRelative(-6.893f, -9.4f)
                lineToRelative(1.779f, -1.332f)
                curveToRelative(2.858f, -2.14f, 4.535f, -5.378f, 4.637f, -8.924f)
                lineTo(11.562f, 2f)
                horizontalLineToRelative(4.49f)
                close()
                moveTo(21.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _Klarna!!
    }

@Suppress("ObjectPropertyName")
private var _Klarna: ImageVector? = null
