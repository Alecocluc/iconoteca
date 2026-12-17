package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Techcrunch: ImageVector
    get() {
        if (_Techcrunch != null) {
            return _Techcrunch!!
        }
        _Techcrunch = ImageVector.Builder(
            name = "Techcrunch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(12f, 4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(8f)
                verticalLineTo(6f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Techcrunch!!
    }

@Suppress("ObjectPropertyName")
private var _Techcrunch: ImageVector? = null
