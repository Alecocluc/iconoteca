package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kaufland: ImageVector
    get() {
        if (_Kaufland != null) {
            return _Kaufland!!
        }
        _Kaufland = ImageVector.Builder(
            name = "Kaufland",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(23.008f, -0.989f)
                horizontalLineTo(0.989f)
                verticalLineTo(0.989f)
                horizontalLineToRelative(22.022f)
                close()
                moveTo(3.773f, 3.776f)
                horizontalLineToRelative(7.651f)
                verticalLineToRelative(7.65f)
                horizontalLineTo(3.773f)
                close()
                moveToRelative(8.801f, 0f)
                verticalLineToRelative(7.652f)
                lineToRelative(7.653f, -7.652f)
                close()
                moveToRelative(-8.801f, 8.8f)
                horizontalLineToRelative(7.651f)
                verticalLineToRelative(7.651f)
                horizontalLineTo(3.773f)
                close()
                moveToRelative(8.801f, -0.004f)
                verticalLineToRelative(7.652f)
                horizontalLineToRelative(7.653f)
                close()
            }
        }.build()
        return _Kaufland!!
    }

@Suppress("ObjectPropertyName")
private var _Kaufland: ImageVector? = null
