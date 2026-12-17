package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kick: ImageVector
    get() {
        if (_Kick != null) {
            return _Kick!!
        }
        _Kick = ImageVector.Builder(
            name = "Kick",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.333f, 0f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(5.333f)
                horizontalLineTo(12f)
                verticalLineTo(2.667f)
                horizontalLineToRelative(2.667f)
                verticalLineTo(0f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                horizontalLineTo(20f)
                verticalLineToRelative(2.667f)
                horizontalLineToRelative(-2.667f)
                verticalLineToRelative(2.666f)
                horizontalLineTo(20f)
                verticalLineTo(16f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-2.667f)
                horizontalLineTo(12f)
                verticalLineToRelative(-2.666f)
                horizontalLineTo(9.333f)
                verticalLineTo(24f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Kick!!
    }

@Suppress("ObjectPropertyName")
private var _Kick: ImageVector? = null
