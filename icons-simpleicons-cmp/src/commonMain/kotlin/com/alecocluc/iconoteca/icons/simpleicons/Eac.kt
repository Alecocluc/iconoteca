package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Eac: ImageVector
    get() {
        if (_Eac != null) {
            return _Eac!!
        }
        _Eac = ImageVector.Builder(
            name = "Eac",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.667f, 24f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(-2.667f)
                horizontalLineTo(2.667f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(-2.666f)
                horizontalLineTo(2.667f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(2.667f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                verticalLineToRelative(24f)
                close()
                moveToRelative(21.334f, -2.667f)
                horizontalLineToRelative(-2.668f)
                verticalLineTo(2.667f)
                horizontalLineToRelative(2.668f)
                verticalLineTo(0f)
                horizontalLineToRelative(-5.333f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(5.333f)
                close()
                moveTo(13.334f, 0f)
                horizontalLineTo(8f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(2.667f)
                verticalLineTo(13.335f)
                horizontalLineToRelative(2.667f)
                verticalLineTo(24f)
                horizontalLineTo(16f)
                verticalLineTo(0f)
                close()
                moveToRelative(0f, 10.667f)
                horizontalLineToRelative(-2.667f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(2.667f)
                close()
            }
        }.build()
        return _Eac!!
    }

@Suppress("ObjectPropertyName")
private var _Eac: ImageVector? = null
