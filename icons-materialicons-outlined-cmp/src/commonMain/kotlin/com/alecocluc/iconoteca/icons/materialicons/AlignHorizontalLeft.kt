package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AlignHorizontalLeft: ImageVector
    get() {
        if (_AlignHorizontalLeft != null) {
            return _AlignHorizontalLeft!!
        }
        _AlignHorizontalLeft = ImageVector.Builder(
            name = "AlignHorizontalLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 22f)
                horizontalLineTo(2f)
                verticalLineTo(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(20f)
                close()
                moveTo(22f, 7f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(16f)
                verticalLineTo(7f)
                close()
                moveToRelative(-6f, 7f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _AlignHorizontalLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalLeft: ImageVector? = null
