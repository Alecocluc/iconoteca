package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Mix: ImageVector
    get() {
        if (_Mix != null) {
            return _Mix!!
        }
        _Mix = ImageVector.Builder(
            name = "Mix",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                lineTo(0f, 412.9f)
                curveToRelative(0f, 56.2f, 88f, 58.1f, 88f, 0f)
                lineToRelative(0f, -238.6f)
                curveToRelative(7.9f, -52.9f, 88f, -50.4f, 88f, 6.5f)
                lineToRelative(0f, 175.3f)
                curveToRelative(0f, 57.9f, 96f, 58f, 96f, 0f)
                lineTo(272f, 240f)
                curveToRelative(5.3f, -54.7f, 88f, -52.5f, 88f, 4.3f)
                lineToRelative(0f, 23.8f)
                curveToRelative(0f, 59.9f, 88f, 56.6f, 88f, 0f)
                lineTo(448f, 64f)
                lineTo(0f, 64f)
                close()
            }
        }.build()
        return _Mix!!
    }

@Suppress("ObjectPropertyName")
private var _Mix: ImageVector? = null
