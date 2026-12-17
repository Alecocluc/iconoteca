package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.StoreAlt: ImageVector
    get() {
        if (_StoreAlt != null) {
            return _StoreAlt!!
        }
        _StoreAlt = ImageVector.Builder(
            name = "StoreAlt",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 181.1f)
                lineTo(78.3f, 67.4f)
                curveTo(89.2f, 45.7f, 111.3f, 32f, 135.6f, 32f)
                lineToRelative(304.9f, 0f)
                curveToRelative(24.2f, 0f, 46.4f, 13.7f, 57.2f, 35.4f)
                lineToRelative(56.8f, 113.7f)
                curveToRelative(3.6f, 7.2f, 5.5f, 15.1f, 5.5f, 23.2f)
                curveToRelative(0f, 27.3f, -21.2f, 49.7f, -48f, 51.6f)
                lineTo(512f, 448f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -192f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-192f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -176.1f)
                curveToRelative(-26.8f, -1.9f, -48f, -24.3f, -48f, -51.6f)
                curveToRelative(0f, -8f, 1.9f, -16f, 5.5f, -23.2f)
                close()
                moveTo(128f, 256f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(128f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -112f)
                lineToRelative(-160f, 0f)
                close()
            }
        }.build()
        return _StoreAlt!!
    }

@Suppress("ObjectPropertyName")
private var _StoreAlt: ImageVector? = null
