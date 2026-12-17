package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Dyalog: ImageVector
    get() {
        if (_Dyalog != null) {
            return _Dyalog!!
        }
        _Dyalog = ImageVector.Builder(
            name = "Dyalog",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 32f)
                lineToRelative(0f, 119.2f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -55.2f)
                lineToRelative(107.2f, 0f)
                curveTo(300.6f, 96f, 368f, 176.2f, 368f, 255.9f)
                curveTo(368f, 332f, 309.4f, 416f, 187.2f, 416f)
                lineToRelative(-171.2f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(171.2f, 0f)
                curveTo(347.9f, 480f, 432f, 367.3f, 432f, 255.9f)
                curveTo(432f, 197.2f, 409.9f, 142.5f, 369.7f, 101.6f)
                curveTo(324.9f, 56f, 261.7f, 32f, 187.2f, 32f)
                lineTo(16f, 32f)
                close()
            }
        }.build()
        return _Dyalog!!
    }

@Suppress("ObjectPropertyName")
private var _Dyalog: ImageVector? = null
