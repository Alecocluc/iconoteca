package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Key: ImageVector
    get() {
        if (_Key != null) {
            return _Key!!
        }
        _Key = ImageVector.Builder(
            name = "Key",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(336f, 352f)
                curveToRelative(97.2f, 0f, 176f, -78.8f, 176f, -176f)
                reflectiveCurveTo(433.2f, 0f, 336f, 0f)
                reflectiveCurveTo(160f, 78.8f, 160f, 176f)
                curveToRelative(0f, 18.7f, 2.9f, 36.8f, 8.3f, 53.7f)
                lineTo(7f, 391f)
                curveToRelative(-4.5f, 4.5f, -7f, 10.6f, -7f, 17f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -40f)
                lineToRelative(40f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -40f)
                lineToRelative(40f, 0f)
                curveToRelative(6.4f, 0f, 12.5f, -2.5f, 17f, -7f)
                lineToRelative(33.3f, -33.3f)
                curveToRelative(16.9f, 5.4f, 35f, 8.3f, 53.7f, 8.3f)
                close()
                moveTo(376f, 96f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, 80f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -80f)
                close()
            }
        }.build()
        return _Key!!
    }

@Suppress("ObjectPropertyName")
private var _Key: ImageVector? = null
