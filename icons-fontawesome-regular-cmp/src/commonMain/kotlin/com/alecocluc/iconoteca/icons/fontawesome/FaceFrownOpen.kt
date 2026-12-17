package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceFrownOpen: ImageVector
    get() {
        if (_FaceFrownOpen != null) {
            return _FaceFrownOpen!!
        }
        _FaceFrownOpen = ImageVector.Builder(
            name = "FaceFrownOpen",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464f, 256f)
                arcToRelative(208f, 208f, 0f, true, false, -416f, 0f)
                arcToRelative(208f, 208f, 0f, true, false, 416f, 0f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveTo(182.4f, 382.5f)
                curveToRelative(-12.4f, 5.2f, -26.5f, -4.1f, -21.1f, -16.4f)
                curveToRelative(16f, -36.6f, 52.4f, -62.1f, 94.8f, -62.1f)
                reflectiveCurveToRelative(78.8f, 25.6f, 94.8f, 62.1f)
                curveToRelative(5.4f, 12.3f, -8.7f, 21.6f, -21.1f, 16.4f)
                curveToRelative(-22.4f, -9.5f, -47.4f, -14.8f, -73.7f, -14.8f)
                reflectiveCurveToRelative(-51.3f, 5.3f, -73.7f, 14.8f)
                close()
                moveTo(144f, 208f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(192f, -32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _FaceFrownOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FaceFrownOpen: ImageVector? = null
