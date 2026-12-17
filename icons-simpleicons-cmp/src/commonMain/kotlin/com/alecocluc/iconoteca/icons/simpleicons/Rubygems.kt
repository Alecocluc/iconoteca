package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rubygems: ImageVector
    get() {
        if (_Rubygems != null) {
            return _Rubygems!!
        }
        _Rubygems = ImageVector.Builder(
            name = "Rubygems",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.81f, 7.9f)
                lineToRelative(-2.97f, 2.95f)
                lineToRelative(7.19f, 7.18f)
                lineToRelative(2.96f, -2.95f)
                lineToRelative(4.22f, -4.23f)
                lineToRelative(-2.96f, -2.96f)
                verticalLineToRelative(-0.01f)
                horizontalLineTo(7.8f)
                close()
                moveTo(12f, 0f)
                lineTo(1.53f, 6f)
                verticalLineToRelative(12f)
                lineTo(12f, 24f)
                lineToRelative(10.47f, -6f)
                verticalLineTo(6f)
                lineTo(12f, 0f)
                close()
                moveToRelative(8.47f, 16.85f)
                lineTo(12f, 21.73f)
                lineToRelative(-8.47f, -4.88f)
                verticalLineTo(7.12f)
                lineTo(12f, 2.24f)
                lineToRelative(8.47f, 4.88f)
                verticalLineToRelative(9.73f)
                close()
            }
        }.build()
        return _Rubygems!!
    }

@Suppress("ObjectPropertyName")
private var _Rubygems: ImageVector? = null
