package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Festival: ImageVector
    get() {
        if (_Festival != null) {
            return _Festival!!
        }
        _Festival = ImageVector.Builder(
            name = "Festival",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 5.7f)
                verticalLineTo(4f)
                horizontalLineToRelative(3f)
                lineToRelative(-1f, -1.49f)
                lineTo(16f, 1f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(4.7f)
                lineTo(2f, 12f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-5f)
                lineToRelative(3.03f, -2f)
                lineTo(15f, 17f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(7f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _Festival!!
    }

@Suppress("ObjectPropertyName")
private var _Festival: ImageVector? = null
