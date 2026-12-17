package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.TrashAlt: ImageVector
    get() {
        if (_TrashAlt != null) {
            return _TrashAlt!!
        }
        _TrashAlt = ImageVector.Builder(
            name = "TrashAlt",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166.2f, -16f)
                curveToRelative(-13.3f, 0f, -25.3f, 8.3f, -30f, 20.8f)
                lineTo(120f, 48f)
                lineTo(24f, 48f)
                curveTo(10.7f, 48f, 0f, 58.7f, 0f, 72f)
                reflectiveCurveTo(10.7f, 96f, 24f, 96f)
                lineToRelative(400f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-96f, 0f)
                lineToRelative(-16.2f, -43.2f)
                curveTo(307.1f, -7.7f, 295.2f, -16f, 281.8f, -16f)
                lineTo(166.2f, -16f)
                close()
                moveTo(32f, 144f)
                lineToRelative(0f, 304f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -304f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 304f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(96f, 464f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -304f)
                lineToRelative(-48f, 0f)
                close()
                moveToRelative(160f, 72f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -176f)
                close()
                moveToRelative(112f, 0f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -176f)
                close()
            }
        }.build()
        return _TrashAlt!!
    }

@Suppress("ObjectPropertyName")
private var _TrashAlt: ImageVector? = null
