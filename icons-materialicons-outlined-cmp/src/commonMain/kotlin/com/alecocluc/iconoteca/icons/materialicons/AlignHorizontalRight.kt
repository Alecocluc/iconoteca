package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AlignHorizontalRight: ImageVector
    get() {
        if (_AlignHorizontalRight != null) {
            return _AlignHorizontalRight!!
        }
        _AlignHorizontalRight = ImageVector.Builder(
            name = "AlignHorizontalRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(-2f)
                verticalLineTo(2f)
                close()
                moveTo(2f, 10f)
                horizontalLineToRelative(16f)
                verticalLineTo(7f)
                horizontalLineTo(2f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(6f, 7f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _AlignHorizontalRight!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalRight: ImageVector? = null
