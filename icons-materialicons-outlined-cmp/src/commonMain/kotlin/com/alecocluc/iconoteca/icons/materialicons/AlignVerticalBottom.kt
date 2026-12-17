package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AlignVerticalBottom: ImageVector
    get() {
        if (_AlignVerticalBottom != null) {
            return _AlignVerticalBottom!!
        }
        _AlignVerticalBottom = ImageVector.Builder(
            name = "AlignVerticalBottom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 22f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(2f)
                close()
                moveTo(10f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(3f)
                verticalLineTo(2f)
                close()
                moveToRelative(7f, 6f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _AlignVerticalBottom!!
    }

@Suppress("ObjectPropertyName")
private var _AlignVerticalBottom: ImageVector? = null
