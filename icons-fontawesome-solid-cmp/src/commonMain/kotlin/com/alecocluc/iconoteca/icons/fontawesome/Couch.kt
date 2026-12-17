package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Couch: ImageVector
    get() {
        if (_Couch != null) {
            return _Couch!!
        }
        _Couch = ImageVector.Builder(
            name = "Couch",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 272f)
                curveTo(144f, 224.7f, 109.8f, 185.4f, 64.8f, 177.5f)
                curveTo(72f, 113.6f, 126.2f, 64f, 192f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(65.8f, 0f, 120f, 49.6f, 127.2f, 113.5f)
                curveToRelative(-45f, 8f, -79.2f, 47.2f, -79.2f, 94.5f)
                lineToRelative(0f, 32f)
                lineToRelative(-352f, 0f)
                lineToRelative(0f, -32f)
                close()
                moveTo(0f, 384f)
                lineTo(0f, 272f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 80f)
                lineToRelative(448f, 0f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                close()
            }
        }.build()
        return _Couch!!
    }

@Suppress("ObjectPropertyName")
private var _Couch: ImageVector? = null
