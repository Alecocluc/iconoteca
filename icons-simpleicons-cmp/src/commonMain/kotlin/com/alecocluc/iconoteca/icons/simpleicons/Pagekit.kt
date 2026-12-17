package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pagekit: ImageVector
    get() {
        if (_Pagekit != null) {
            return _Pagekit!!
        }
        _Pagekit = ImageVector.Builder(
            name = "Pagekit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.401f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(9.6f)
                verticalLineToRelative(-3.527f)
                horizontalLineTo(5.929f)
                verticalLineTo(3.526f)
                horizontalLineToRelative(12.146f)
                verticalLineToRelative(13.421f)
                horizontalLineToRelative(-6.073f)
                verticalLineToRelative(3.525f)
                horizontalLineTo(21.6f)
                verticalLineTo(0f)
                horizontalLineTo(2.401f)
                close()
            }
        }.build()
        return _Pagekit!!
    }

@Suppress("ObjectPropertyName")
private var _Pagekit: ImageVector? = null
