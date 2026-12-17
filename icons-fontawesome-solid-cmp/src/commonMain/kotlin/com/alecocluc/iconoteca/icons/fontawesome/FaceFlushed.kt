package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceFlushed: ImageVector
    get() {
        if (_FaceFlushed != null) {
            return _FaceFlushed!!
        }
        _FaceFlushed = ImageVector.Builder(
            name = "FaceFlushed",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveTo(168f, 392f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(128f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-128f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
                moveToRelative(-8f, -96f)
                arcToRelative(72f, 72f, 0f, true, false, 0f, -144f)
                arcToRelative(72f, 72f, 0f, true, false, 0f, 144f)
                close()
                moveToRelative(264f, -72f)
                arcToRelative(72f, 72f, 0f, true, false, -144f, 0f)
                arcToRelative(72f, 72f, 0f, true, false, 144f, 0f)
                close()
                moveToRelative(-288f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(192f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
            }
        }.build()
        return _FaceFlushed!!
    }

@Suppress("ObjectPropertyName")
private var _FaceFlushed: ImageVector? = null
