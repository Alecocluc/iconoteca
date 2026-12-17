package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DongSign: ImageVector
    get() {
        if (_DongSign != null) {
            return _DongSign!!
        }
        _DongSign = ImageVector.Builder(
            name = "DongSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, -16f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-104f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(104f, 0f)
                lineToRelative(0f, 72.2f)
                curveToRelative(-22.9f, -15.3f, -50.4f, -24.2f, -80f, -24.2f)
                curveToRelative(-79.5f, 0f, -144f, 64.5f, -144f, 144f)
                reflectiveCurveTo(96.5f, 432f, 176f, 432f)
                curveToRelative(30f, 0f, 57.8f, -9.1f, 80.8f, -24.8f)
                curveToRelative(3.3f, 14.2f, 16f, 24.8f, 31.2f, 24.8f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -304f)
                lineToRelative(40f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
                moveTo(96f, 288f)
                arcToRelative(80f, 80f, 0f, true, true, 160f, 0f)
                arcToRelative(80f, 80f, 0f, true, true, -160f, 0f)
                close()
                moveTo(24f, 464f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(336f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(24f, 464f)
                close()
            }
        }.build()
        return _DongSign!!
    }

@Suppress("ObjectPropertyName")
private var _DongSign: ImageVector? = null
