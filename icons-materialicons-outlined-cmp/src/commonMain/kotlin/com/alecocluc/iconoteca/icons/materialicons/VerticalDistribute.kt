package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.VerticalDistribute: ImageVector
    get() {
        if (_VerticalDistribute != null) {
            return _VerticalDistribute!!
        }
        _VerticalDistribute = ImageVector.Builder(
            name = "VerticalDistribute",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineTo(2f)
                horizontalLineToRelative(20f)
                close()
                moveTo(7f, 10.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-3f)
                horizontalLineTo(7f)
                close()
                moveTo(2f, 20f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-2f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _VerticalDistribute!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalDistribute: ImageVector? = null
