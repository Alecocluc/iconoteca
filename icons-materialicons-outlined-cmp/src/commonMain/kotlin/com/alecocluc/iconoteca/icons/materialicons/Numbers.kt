package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Numbers: ImageVector
    get() {
        if (_Numbers != null) {
            return _Numbers!!
        }
        _Numbers = ImageVector.Builder(
            name = "Numbers",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.5f, 10f)
                lineToRelative(0.5f, -2f)
                horizontalLineToRelative(-4f)
                lineToRelative(1f, -4f)
                horizontalLineToRelative(-2f)
                lineToRelative(-1f, 4f)
                horizontalLineToRelative(-4f)
                lineToRelative(1f, -4f)
                horizontalLineToRelative(-2f)
                lineTo(9f, 8f)
                horizontalLineTo(5f)
                lineToRelative(-0.5f, 2f)
                horizontalLineToRelative(4f)
                lineToRelative(-1f, 4f)
                horizontalLineToRelative(-4f)
                lineTo(3f, 16f)
                horizontalLineToRelative(4f)
                lineToRelative(-1f, 4f)
                horizontalLineToRelative(2f)
                lineToRelative(1f, -4f)
                horizontalLineToRelative(4f)
                lineToRelative(-1f, 4f)
                horizontalLineToRelative(2f)
                lineToRelative(1f, -4f)
                horizontalLineToRelative(4f)
                lineToRelative(0.5f, -2f)
                horizontalLineToRelative(-4f)
                lineToRelative(1f, -4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-7f, 4f)
                horizontalLineToRelative(-4f)
                lineToRelative(1f, -4f)
                horizontalLineToRelative(4f)
                lineToRelative(-1f, 4f)
                close()
            }
        }.build()
        return _Numbers!!
    }

@Suppress("ObjectPropertyName")
private var _Numbers: ImageVector? = null
