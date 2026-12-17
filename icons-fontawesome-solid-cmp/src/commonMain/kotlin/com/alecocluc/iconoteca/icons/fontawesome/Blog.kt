package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Blog: ImageVector
    get() {
        if (_Blog != null) {
            return _Blog!!
        }
        _Blog = ImageVector.Builder(
            name = "Blog",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 24f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                curveToRelative(145.8f, 0f, 264f, 118.2f, 264f, 264f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -119.3f, -96.7f, -216f, -216f, -216f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveTo(80f, 96f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                reflectiveCurveToRelative(48f, -21.5f, 48f, -48f)
                reflectiveCurveToRelative(-21.5f, -48f, -48f, -48f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                reflectiveCurveTo(255.5f, 512f, 176f, 512f)
                reflectiveCurveTo(32f, 447.5f, 32f, 368f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                close()
                moveToRelative(168f, 0f)
                curveToRelative(92.8f, 0f, 168f, 75.2f, 168f, 168f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -66.3f, -53.7f, -120f, -120f, -120f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _Blog!!
    }

@Suppress("ObjectPropertyName")
private var _Blog: ImageVector? = null
