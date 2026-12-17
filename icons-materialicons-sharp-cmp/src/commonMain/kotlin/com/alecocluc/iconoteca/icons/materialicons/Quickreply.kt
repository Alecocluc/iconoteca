package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Quickreply: ImageVector
    get() {
        if (_Quickreply != null) {
            return _Quickreply!!
        }
        _Quickreply = ImageVector.Builder(
            name = "Quickreply",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(20f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.5f, 16f)
                horizontalLineToRelative(-2.2f)
                lineToRelative(1.7f, -4f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _Quickreply!!
    }

@Suppress("ObjectPropertyName")
private var _Quickreply: ImageVector? = null
