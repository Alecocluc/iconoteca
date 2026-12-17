package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Ribbon: ImageVector
    get() {
        if (_Ribbon != null) {
            return _Ribbon!!
        }
        _Ribbon = ImageVector.Builder(
            name = "Ribbon",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.1f, 0f)
                curveToRelative(33.4f, 0f, 64.5f, 17.4f, 81.9f, 45.9f)
                curveToRelative(1.2f, 2f, 13f, 21.3f, 35.3f, 57.8f)
                curveToRelative(21.1f, 34.5f, 18.3f, 78.5f, -7f, 110f)
                lineTo(278.3f, 297.7f)
                lineTo(364.5f, 406f)
                curveToRelative(5.5f, 6.9f, 4.4f, 16.9f, -2.5f, 22.5f)
                lineToRelative(-80f, 64f)
                curveToRelative(-6.9f, 5.5f, -17f, 4.4f, -22.5f, -2.5f)
                lineTo(38.6f, 213.8f)
                curveTo(13.3f, 182.3f, 10.5f, 138.3f, 31.6f, 103.8f)
                curveTo(54f, 67.2f, 65.7f, 47.9f, 67f, 45.9f)
                curveTo(84.4f, 17.4f, 115.4f, 0f, 148.9f, 0f)
                lineToRelative(86.3f, 0f)
                close()
                moveTo(192f, 189.2f)
                lineToRelative(48.6f, -61.2f)
                lineToRelative(-97.3f, 0f)
                lineToRelative(48.6f, 61.2f)
                close()
                moveTo(75f, 336.2f)
                lineToRelative(86.2f, 107.8f)
                lineToRelative(-36.8f, 46f)
                curveToRelative(-5.5f, 6.9f, -15.6f, 8f, -22.5f, 2.5f)
                lineToRelative(-80f, -64f)
                curveToRelative(-6.9f, -5.5f, -8f, -15.6f, -2.5f, -22.5f)
                lineTo(75f, 336.2f)
                close()
            }
        }.build()
        return _Ribbon!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon: ImageVector? = null
