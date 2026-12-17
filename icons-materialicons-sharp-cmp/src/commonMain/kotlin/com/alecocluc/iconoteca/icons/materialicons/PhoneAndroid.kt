package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhoneAndroid: ImageVector
    get() {
        if (_PhoneAndroid != null) {
            return _PhoneAndroid!!
        }
        _PhoneAndroid = ImageVector.Builder(
            name = "PhoneAndroid",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(14f)
                verticalLineTo(1f)
                close()
                moveToRelative(-5f, 20f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(3f, -3f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _PhoneAndroid!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneAndroid: ImageVector? = null
