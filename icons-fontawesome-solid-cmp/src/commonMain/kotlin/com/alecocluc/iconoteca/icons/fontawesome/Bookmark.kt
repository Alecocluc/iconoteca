package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bookmark: ImageVector
    get() {
        if (_Bookmark != null) {
            return _Bookmark!!
        }
        _Bookmark = ImageVector.Builder(
            name = "Bookmark",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineTo(0f, 480f)
                curveToRelative(0f, 11.5f, 6.2f, 22.2f, 16.2f, 27.8f)
                reflectiveCurveToRelative(22.3f, 5.5f, 32.2f, -0.4f)
                lineTo(192f, 421.3f)
                lineTo(335.5f, 507.4f)
                curveToRelative(9.9f, 5.9f, 22.2f, 6.1f, 32.2f, 0.4f)
                reflectiveCurveTo(384f, 491.5f, 384f, 480f)
                lineToRelative(0f, -416f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 0f)
                close()
            }
        }.build()
        return _Bookmark!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark: ImageVector? = null
