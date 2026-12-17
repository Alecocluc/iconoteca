package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WbShade: ImageVector
    get() {
        if (_WbShade != null) {
            return _WbShade!!
        }
        _WbShade = ImageVector.Builder(
            name = "WbShade",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 12f)
                verticalLineToRelative(2.5f)
                lineToRelative(5.5f, 5.5f)
                horizontalLineTo(22f)
                lineToRelative(-8f, -8f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineToRelative(3f)
                lineToRelative(-3f, -3f)
                verticalLineToRelative(3f)
                close()
                moveTo(8f, 4f)
                lineToRelative(-6f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(8f)
                verticalLineTo(10f)
                horizontalLineToRelative(2f)
                lineTo(8f, 4f)
                close()
                moveToRelative(1f, 10f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _WbShade!!
    }

@Suppress("ObjectPropertyName")
private var _WbShade: ImageVector? = null
