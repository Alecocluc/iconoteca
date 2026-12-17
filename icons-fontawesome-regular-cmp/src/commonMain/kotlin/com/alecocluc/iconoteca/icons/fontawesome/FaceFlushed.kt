package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceFlushed: ImageVector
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
                moveTo(464f, 256f)
                arcToRelative(208f, 208f, 0f, true, true, -416f, 0f)
                arcToRelative(208f, 208f, 0f, true, true, 416f, 0f)
                close()
                moveTo(256f, 0f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                close()
                moveTo(160f, 248f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(216f, -24f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveTo(192f, 352f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(128f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-128f, 0f)
                close()
                moveTo(160f, 176f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, -96f)
                close()
                moveToRelative(0f, 128f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
                moveToRelative(144f, -80f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(80f, 80f, 0f, true, false, -160f, 0f)
                arcToRelative(80f, 80f, 0f, true, false, 160f, 0f)
                close()
            }
        }.build()
        return _FaceFlushed!!
    }

@Suppress("ObjectPropertyName")
private var _FaceFlushed: ImageVector? = null
