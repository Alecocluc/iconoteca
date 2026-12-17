package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Tags: ImageVector
    get() {
        if (_Tags != null) {
            return _Tags!!
        }
        _Tags = ImageVector.Builder(
            name = "Tags",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(401.2f, 39.1f)
                lineTo(549.4f, 189.4f)
                curveToRelative(27.7f, 28.1f, 27.7f, 73.1f, 0f, 101.2f)
                lineTo(393f, 448.9f)
                curveToRelative(-9.3f, 9.4f, -24.5f, 9.5f, -33.9f, 0.2f)
                reflectiveCurveToRelative(-9.5f, -24.5f, -0.2f, -33.9f)
                lineTo(515.3f, 256.8f)
                curveToRelative(9.2f, -9.3f, 9.2f, -24.4f, 0f, -33.7f)
                lineTo(367f, 72.9f)
                curveToRelative(-9.3f, -9.4f, -9.2f, -24.6f, 0.2f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.2f, 33.9f, 0.2f)
                close()
                moveTo(32.1f, 229.5f)
                lineTo(32.1f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(133.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineToRelative(144f, 144f)
                curveToRelative(25f, 25f, 25f, 65.5f, 0f, 90.5f)
                lineTo(285.4f, 418.7f)
                curveToRelative(-25f, 25f, -65.5f, 25f, -90.5f, 0f)
                lineToRelative(-144f, -144f)
                curveToRelative(-12f, -12f, -18.7f, -28.3f, -18.7f, -45.3f)
                close()
                moveToRelative(144f, -85.5f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
            }
        }.build()
        return _Tags!!
    }

@Suppress("ObjectPropertyName")
private var _Tags: ImageVector? = null
