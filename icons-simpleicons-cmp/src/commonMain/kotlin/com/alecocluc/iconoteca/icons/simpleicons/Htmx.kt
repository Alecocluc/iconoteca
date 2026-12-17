package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Htmx: ImageVector
    get() {
        if (_Htmx != null) {
            return _Htmx!!
        }
        _Htmx = ImageVector.Builder(
            name = "Htmx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 13.01f)
                verticalLineToRelative(-2f)
                lineToRelative(7.09f, -2.98f)
                lineToRelative(0.58f, 1.94f)
                lineToRelative(-5.1f, 2.05f)
                lineToRelative(5.16f, 2.05f)
                lineToRelative(-0.63f, 1.9f)
                close()
                moveToRelative(16.37f, 1.03f)
                lineToRelative(5.18f, -2f)
                lineToRelative(-5.16f, -2.09f)
                lineToRelative(0.65f, -1.88f)
                lineTo(24f, 10.95f)
                verticalLineToRelative(2.12f)
                lineTo(17f, 16f)
                close()
                moveToRelative(-2.85f, -9.98f)
                horizontalLineTo(16f)
                lineToRelative(-5.47f, 15.88f)
                horizontalLineTo(8.05f)
                close()
            }
        }.build()
        return _Htmx!!
    }

@Suppress("ObjectPropertyName")
private var _Htmx: ImageVector? = null
