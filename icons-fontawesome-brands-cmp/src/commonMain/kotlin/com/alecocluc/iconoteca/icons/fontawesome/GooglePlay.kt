package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.GooglePlay: ImageVector
    get() {
        if (_GooglePlay != null) {
            return _GooglePlay!!
        }
        _GooglePlay = ImageVector.Builder(
            name = "GooglePlay",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(293.6f, 234.3f)
                lineTo(72.9f, 13f)
                lineTo(353.7f, 174.2f)
                lineTo(293.6f, 234.3f)
                close()
                moveTo(15.3f, 0f)
                curveTo(2.3f, 6.8f, -6.4f, 19.2f, -6.4f, 35.3f)
                lineToRelative(0f, 441.3f)
                curveToRelative(0f, 16.1f, 8.7f, 28.5f, 21.7f, 35.3f)
                lineTo(271.9f, 255.9f)
                lineTo(15.3f, 0f)
                close()
                moveTo(440.5f, 225.6f)
                lineToRelative(-58.9f, -34.1f)
                lineToRelative(-65.7f, 64.5f)
                lineToRelative(65.7f, 64.5f)
                lineToRelative(60.1f, -34.1f)
                curveToRelative(18f, -14.3f, 18f, -46.5f, -1.2f, -60.8f)
                close()
                moveTo(72.9f, 499f)
                lineTo(353.7f, 337.8f)
                lineTo(293.6f, 277.7f)
                lineTo(72.9f, 499f)
                close()
            }
        }.build()
        return _GooglePlay!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePlay: ImageVector? = null
