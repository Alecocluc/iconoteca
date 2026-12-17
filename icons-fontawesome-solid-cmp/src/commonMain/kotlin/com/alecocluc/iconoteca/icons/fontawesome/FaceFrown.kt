package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceFrown: ImageVector
    get() {
        if (_FaceFrown != null) {
            return _FaceFrown!!
        }
        _FaceFrown = ImageVector.Builder(
            name = "FaceFrown",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveToRelative(90.6f, -113.9f)
                curveToRelative(-20.4f, -28f, -53.4f, -46.1f, -90.6f, -46.1f)
                reflectiveCurveToRelative(-70.2f, 18.1f, -90.6f, 46.1f)
                curveToRelative(-7.8f, 10.7f, -22.8f, 13.1f, -33.5f, 5.3f)
                reflectiveCurveToRelative(-13.1f, -22.8f, -5.3f, -33.5f)
                curveTo(155.7f, 330f, 202.8f, 304f, 256f, 304f)
                reflectiveCurveToRelative(100.3f, 26f, 129.4f, 65.9f)
                curveToRelative(7.8f, 10.7f, 5.4f, 25.7f, -5.3f, 33.5f)
                reflectiveCurveToRelative(-25.7f, 5.4f, -33.5f, -5.3f)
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
        return _FaceFrown!!
    }

@Suppress("ObjectPropertyName")
private var _FaceFrown: ImageVector? = null
