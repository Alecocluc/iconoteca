package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PermMedia: ImageVector
    get() {
        if (_PermMedia != null) {
            return _PermMedia!!
        }
        _PermMedia = ImageVector.Builder(
            name = "PermMedia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                horizontalLineTo(0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-2f)
                horizontalLineTo(2f)
                verticalLineTo(6f)
                close()
                moveToRelative(22f, -2f)
                horizontalLineTo(14f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                close()
                moveTo(7f, 15f)
                lineToRelative(4.5f, -6f)
                lineToRelative(3.5f, 4.51f)
                lineToRelative(2.5f, -3.01f)
                lineTo(21f, 15f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _PermMedia!!
    }

@Suppress("ObjectPropertyName")
private var _PermMedia: ImageVector? = null
