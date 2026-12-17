package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Xdadevelopers: ImageVector
    get() {
        if (_Xdadevelopers != null) {
            return _Xdadevelopers!!
        }
        _Xdadevelopers = ImageVector.Builder(
            name = "Xdadevelopers",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.84f, 3.052f)
                verticalLineTo(0f)
                horizontalLineToRelative(7.843f)
                verticalLineToRelative(17.583f)
                horizontalLineTo(13.84f)
                verticalLineToRelative(-3.024f)
                horizontalLineToRelative(4.591f)
                verticalLineTo(3.052f)
                close()
                moveTo(5.569f, 14.53f)
                verticalLineTo(3.024f)
                horizontalLineToRelative(4.592f)
                verticalLineTo(0f)
                horizontalLineTo(2.318f)
                verticalLineToRelative(17.583f)
                horizontalLineTo(6.98f)
                lineTo(10.16f, 24f)
                verticalLineToRelative(-9.483f)
                close()
            }
        }.build()
        return _Xdadevelopers!!
    }

@Suppress("ObjectPropertyName")
private var _Xdadevelopers: ImageVector? = null
