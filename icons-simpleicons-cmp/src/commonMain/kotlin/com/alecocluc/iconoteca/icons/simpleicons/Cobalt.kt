package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cobalt: ImageVector
    get() {
        if (_Cobalt != null) {
            return _Cobalt!!
        }
        _Cobalt = ImageVector.Builder(
            name = "Cobalt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 4.363f)
                verticalLineToRelative(2.778f)
                lineToRelative(9.475f, 5.152f)
                lineTo(0f, 16.859f)
                verticalLineToRelative(2.778f)
                lineToRelative(12.857f, -6.418f)
                verticalLineTo(11.49f)
                close()
                moveToRelative(11.143f, 0f)
                verticalLineToRelative(2.778f)
                lineToRelative(9.474f, 5.152f)
                lineToRelative(-9.474f, 4.566f)
                verticalLineToRelative(2.778f)
                lineTo(24f, 13.219f)
                verticalLineTo(11.49f)
                close()
            }
        }.build()
        return _Cobalt!!
    }

@Suppress("ObjectPropertyName")
private var _Cobalt: ImageVector? = null
