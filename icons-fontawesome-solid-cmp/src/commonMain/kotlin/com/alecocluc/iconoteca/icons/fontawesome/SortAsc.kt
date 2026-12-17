package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SortAsc: ImageVector
    get() {
        if (_SortAsc != null) {
            return _SortAsc!!
        }
        _SortAsc = ImageVector.Builder(
            name = "SortAsc",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 224f)
                curveToRelative(-12.9f, 0f, -24.6f, -7.8f, -29.6f, -19.8f)
                reflectiveCurveTo(0.2f, 178.5f, 9.4f, 169.4f)
                lineToRelative(160f, -160f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(160f, 160f)
                curveToRelative(9.2f, 9.2f, 11.9f, 22.9f, 6.9f, 34.9f)
                reflectiveCurveTo(364.9f, 224f, 352f, 224f)
                lineTo(32f, 224f)
                close()
            }
        }.build()
        return _SortAsc!!
    }

@Suppress("ObjectPropertyName")
private var _SortAsc: ImageVector? = null
