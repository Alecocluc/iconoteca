package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Indiehackers: ImageVector
    get() {
        if (_Indiehackers != null) {
            return _Indiehackers!!
        }
        _Indiehackers = ImageVector.Builder(
            name = "Indiehackers",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                close()
                moveToRelative(5.4f, 17.2f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(6.8f)
                horizontalLineTo(5.4f)
                verticalLineToRelative(10.4f)
                close()
                moveToRelative(4.8f, 0f)
                horizontalLineToRelative(2.4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3.6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(6.8f)
                horizontalLineToRelative(-2.4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3.6f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2.4f)
                verticalLineToRelative(10.4f)
                close()
            }
        }.build()
        return _Indiehackers!!
    }

@Suppress("ObjectPropertyName")
private var _Indiehackers: ImageVector? = null
