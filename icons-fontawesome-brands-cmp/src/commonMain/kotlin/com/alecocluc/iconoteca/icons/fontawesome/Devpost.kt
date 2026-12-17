package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Devpost: ImageVector
    get() {
        if (_Devpost != null) {
            return _Devpost!!
        }
        _Devpost = ImageVector.Builder(
            name = "Devpost",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 35f)
                lineTo(512f, 256f)
                lineTo(384f, 477f)
                lineTo(128f, 477f)
                lineTo(0f, 256f)
                lineTo(128f, 35f)
                lineTo(384f, 35f)
                close()
                moveTo(162.6f, 120.8f)
                lineToRelative(0f, 270.3f)
                lineToRelative(79.8f, 0f)
                curveToRelative(69.2f, 0f, 137.7f, -40.6f, 137.7f, -135.2f)
                curveToRelative(0f, -98.5f, -57f, -135.2f, -133.9f, -135.2f)
                lineToRelative(-83.7f, 0f)
                close()
                moveToRelative(81.7f, 53f)
                curveToRelative(57f, 0f, 80.6f, 27.2f, 80.6f, 82.2f)
                curveToRelative(0f, 49.1f, -26f, 82.2f, -82.4f, 82.2f)
                lineToRelative(-26.8f, 0f)
                lineToRelative(0f, -164.4f)
                lineToRelative(28.7f, 0f)
                close()
            }
        }.build()
        return _Devpost!!
    }

@Suppress("ObjectPropertyName")
private var _Devpost: ImageVector? = null
