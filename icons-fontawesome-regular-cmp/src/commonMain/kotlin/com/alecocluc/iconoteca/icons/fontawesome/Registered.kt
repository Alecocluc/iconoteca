package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Registered: ImageVector
    get() {
        if (_Registered != null) {
            return _Registered!!
        }
        _Registered = ImageVector.Builder(
            name = "Registered",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 48f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, -416f)
                close()
                moveToRelative(0f, 464f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(200f, 144f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -56f)
                lineToRelative(34.4f, 0f)
                lineToRelative(41f, 68.3f)
                curveToRelative(6.8f, 11.4f, 21.6f, 15f, 32.9f, 8.2f)
                reflectiveCurveToRelative(15f, -21.6f, 8.2f, -32.9f)
                lineToRelative(-30.2f, -50.3f)
                curveToRelative(24.6f, -11.5f, 41.6f, -36.4f, 41.6f, -65.3f)
                curveToRelative(0f, -39.8f, -32.2f, -72f, -72f, -72f)
                lineToRelative(-80f, 0f)
                close()
                moveToRelative(72f, 96f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(56f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-8f, 0f)
                close()
            }
        }.build()
        return _Registered!!
    }

@Suppress("ObjectPropertyName")
private var _Registered: ImageVector? = null
