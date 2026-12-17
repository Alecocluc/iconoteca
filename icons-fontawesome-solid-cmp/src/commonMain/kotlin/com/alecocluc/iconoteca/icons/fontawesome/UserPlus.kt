package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserPlus: ImageVector
    get() {
        if (_UserPlus != null) {
            return _UserPlus!!
        }
        _UserPlus = ImageVector.Builder(
            name = "UserPlus",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285.7f, 304f)
                curveToRelative(98.5f, 0f, 178.3f, 79.8f, 178.3f, 178.3f)
                curveToRelative(0f, 16.4f, -13.3f, 29.7f, -29.7f, 29.7f)
                lineTo(77.7f, 512f)
                curveTo(61.3f, 512f, 48f, 498.7f, 48f, 482.3f)
                curveTo(48f, 383.8f, 127.8f, 304f, 226.3f, 304f)
                lineToRelative(59.4f, 0f)
                close()
                moveTo(528f, 80f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 48f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveTo(256f, 248f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, -240f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, 240f)
                close()
            }
        }.build()
        return _UserPlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserPlus: ImageVector? = null
