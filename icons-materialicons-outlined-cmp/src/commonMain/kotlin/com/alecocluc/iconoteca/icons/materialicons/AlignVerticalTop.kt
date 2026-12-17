package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AlignVerticalTop: ImageVector
    get() {
        if (_AlignVerticalTop != null) {
            return _AlignVerticalTop!!
        }
        _AlignVerticalTop = ImageVector.Builder(
            name = "AlignVerticalTop",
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
                moveTo(7f, 22f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                horizontalLineTo(7f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(7f, -6f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _AlignVerticalTop!!
    }

@Suppress("ObjectPropertyName")
private var _AlignVerticalTop: ImageVector? = null
