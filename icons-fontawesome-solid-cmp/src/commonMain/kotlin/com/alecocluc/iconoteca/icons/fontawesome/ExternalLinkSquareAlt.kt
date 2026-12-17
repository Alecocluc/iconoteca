package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ExternalLinkSquareAlt: ImageVector
    get() {
        if (_ExternalLinkSquareAlt != null) {
            return _ExternalLinkSquareAlt!!
        }
        _ExternalLinkSquareAlt = ImageVector.Builder(
            name = "ExternalLinkSquareAlt",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                close()
                moveTo(168f, 160f)
                curveToRelative(-9.7f, 0f, -18.5f, 5.8f, -22.2f, 14.8f)
                reflectiveCurveToRelative(-1.7f, 19.3f, 5.2f, 26.2f)
                lineToRelative(35f, 35f)
                lineToRelative(-67f, 67f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(24f, 24f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(67f, -67f)
                lineToRelative(35f, 35f)
                curveToRelative(6.9f, 6.9f, 17.2f, 8.9f, 26.2f, 5.2f)
                reflectiveCurveTo(320f, 321.7f, 320f, 312f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-128f, 0f)
                close()
            }
        }.build()
        return _ExternalLinkSquareAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ExternalLinkSquareAlt: ImageVector? = null
