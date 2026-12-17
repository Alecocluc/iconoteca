package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lighthouse: ImageVector
    get() {
        if (_Lighthouse != null) {
            return _Lighthouse!!
        }
        _Lighthouse = ImageVector.Builder(
            name = "Lighthouse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineToRelative(5.5f, 3.5f)
                verticalLineToRelative(5f)
                horizontalLineTo(20f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2.25f)
                lineToRelative(2f, 12.5f)
                horizontalLineTo(4.25f)
                lineToRelative(2f, -12.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(3.53f)
                close()
                moveToRelative(2.94f, 13.25f)
                lineToRelative(-6.22f, 2.26f)
                lineTo(8f, 20.04f)
                lineToRelative(7.5f, -2.75f)
                close()
                moveTo(12f, 3.56f)
                lineTo(9.5f, 5.17f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(5f)
                verticalLineTo(5.15f)
                close()
            }
        }.build()
        return _Lighthouse!!
    }

@Suppress("ObjectPropertyName")
private var _Lighthouse: ImageVector? = null
