package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Passport: ImageVector
    get() {
        if (_Passport != null) {
            return _Passport!!
        }
        _Passport = ImageVector.Builder(
            name = "Passport",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.875f, 0f)
                arcTo(9.6f, 9.6f, 0f, false, false, 2.4f, 9.475f)
                horizontalLineToRelative(4.8f)
                arcTo(4.81f, 4.81f, 0f, false, true, 11.875f, 4.8f)
                close()
                moveToRelative(0.25f, 0f)
                verticalLineToRelative(4.8f)
                arcTo(4.81f, 4.81f, 0f, false, true, 16.8f, 9.475f)
                horizontalLineToRelative(4.8f)
                arcTo(9.6f, 9.6f, 0f, false, false, 12.125f, 0f)
                close()
                moveTo(2.4f, 9.725f)
                verticalLineTo(24f)
                horizontalLineTo(12f)
                verticalLineToRelative(-4.8f)
                horizontalLineTo(7.2f)
                verticalLineTo(9.724f)
                close()
                moveToRelative(9.6f, 9.474f)
                arcToRelative(9.599f, 9.599f, 0f, false, false, 9.6f, -9.474f)
                horizontalLineToRelative(-4.8f)
                arcTo(4.807f, 4.807f, 0f, false, true, 12f, 14.4f)
                close()
            }
        }.build()
        return _Passport!!
    }

@Suppress("ObjectPropertyName")
private var _Passport: ImageVector? = null
