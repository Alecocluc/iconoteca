package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Undertale: ImageVector
    get() {
        if (_Undertale != null) {
            return _Undertale!!
        }
        _Undertale = ImageVector.Builder(
            name = "Undertale",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 0f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(1.5f)
                verticalLineTo(3f)
                horizontalLineTo(0f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineTo(3f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(1.5f)
                horizontalLineTo(21f)
                verticalLineTo(0f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3f)
                horizontalLineTo(9f)
                verticalLineTo(1.5f)
                horizontalLineTo(6f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _Undertale!!
    }

@Suppress("ObjectPropertyName")
private var _Undertale: ImageVector? = null
