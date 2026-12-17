package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Purism: ImageVector
    get() {
        if (_Purism != null) {
            return _Purism!!
        }
        _Purism = ImageVector.Builder(
            name = "Purism",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 19.588f)
                horizontalLineTo(0f)
                verticalLineTo(4.412f)
                horizontalLineToRelative(24f)
                close()
                moveTo(2.824f, 16.765f)
                horizontalLineToRelative(18.352f)
                verticalLineToRelative(-9.53f)
                horizontalLineTo(2.824f)
                close()
            }
        }.build()
        return _Purism!!
    }

@Suppress("ObjectPropertyName")
private var _Purism: ImageVector? = null
