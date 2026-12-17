package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Facebookgaming: ImageVector
    get() {
        if (_Facebookgaming != null) {
            return _Facebookgaming!!
        }
        _Facebookgaming = ImageVector.Builder(
            name = "Facebookgaming",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(15.67f)
                verticalLineToRelative(-7.35f)
                horizontalLineTo(7.35f)
                verticalLineToRelative(-9.3f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(8.33f, 15.68f)
                horizontalLineToRelative(8.32f)
                verticalLineTo(24f)
                horizontalLineTo(24f)
                verticalLineTo(8.32f)
                horizontalLineTo(8.33f)
                close()
            }
        }.build()
        return _Facebookgaming!!
    }

@Suppress("ObjectPropertyName")
private var _Facebookgaming: ImageVector? = null
