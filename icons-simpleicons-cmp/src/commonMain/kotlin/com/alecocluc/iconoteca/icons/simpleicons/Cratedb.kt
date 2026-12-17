package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cratedb: ImageVector
    get() {
        if (_Cratedb != null) {
            return _Cratedb!!
        }
        _Cratedb = ImageVector.Builder(
            name = "Cratedb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 9f)
                verticalLineTo(3f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineTo(0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(12f)
                verticalLineTo(9f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _Cratedb!!
    }

@Suppress("ObjectPropertyName")
private var _Cratedb: ImageVector? = null
