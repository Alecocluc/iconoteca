package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tamiya: ImageVector
    get() {
        if (_Tamiya != null) {
            return _Tamiya!!
        }
        _Tamiya = ImageVector.Builder(
            name = "Tamiya",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 6.408f)
                verticalLineToRelative(4.27f)
                horizontalLineToRelative(4.496f)
                lineToRelative(1.36f, -4.27f)
                close()
                moveToRelative(5.856f, 0f)
                lineToRelative(1.398f, 4.27f)
                horizontalLineToRelative(4.496f)
                verticalLineToRelative(-4.27f)
                close()
                moveToRelative(5.894f, 4.27f)
                lineToRelative(-3.627f, 2.644f)
                lineToRelative(1.398f, 4.27f)
                horizontalLineToRelative(2.23f)
                close()
                moveToRelative(-2.23f, 6.914f)
                lineToRelative(-3.664f, -2.645f)
                lineToRelative(-3.627f, 2.645f)
                close()
                moveToRelative(-7.291f, 0f)
                lineToRelative(1.398f, -4.27f)
                lineTo(0f, 10.678f)
                verticalLineToRelative(6.914f)
                close()
                moveTo(12.25f, 6.408f)
                verticalLineToRelative(4.27f)
                horizontalLineToRelative(4.496f)
                lineToRelative(1.36f, -4.27f)
                close()
                moveToRelative(5.856f, 0f)
                lineToRelative(1.398f, 4.27f)
                horizontalLineTo(24f)
                verticalLineToRelative(-4.27f)
                close()
                moveTo(24f, 10.678f)
                lineToRelative(-3.627f, 2.644f)
                lineToRelative(1.398f, 4.27f)
                horizontalLineTo(24f)
                close()
                moveToRelative(-2.23f, 6.914f)
                lineToRelative(-3.664f, -2.645f)
                lineToRelative(-3.627f, 2.645f)
                close()
                moveToRelative(-7.29f, 0f)
                lineToRelative(1.397f, -4.27f)
                lineToRelative(-3.627f, -2.644f)
                verticalLineToRelative(6.914f)
                close()
            }
        }.build()
        return _Tamiya!!
    }

@Suppress("ObjectPropertyName")
private var _Tamiya: ImageVector? = null
