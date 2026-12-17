package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceKissBeam: ImageVector
    get() {
        if (_FaceKissBeam != null) {
            return _FaceKissBeam!!
        }
        _FaceKissBeam = ImageVector.Builder(
            name = "FaceKissBeam",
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
                moveToRelative(240f, 16f)
                lineToRelative(32f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                curveToRelative(0f, 12.3f, -4.6f, 23.5f, -12.2f, 32f)
                curveToRelative(7.6f, 8.5f, 12.2f, 19.7f, 12.2f, 32f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                lineToRelative(16f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                reflectiveCurveToRelative(-7.2f, -16f, -16f, -16f)
                lineToRelative(-16f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                lineToRelative(16f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                reflectiveCurveToRelative(-7.2f, -16f, -16f, -16f)
                lineToRelative(-16f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                close()
                moveToRelative(-64f, -92f)
                curveToRelative(-15.5f, 0f, -28f, 12.5f, -28f, 28f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -37.6f, 30.4f, -68f, 68f, -68f)
                reflectiveCurveToRelative(68f, 30.4f, 68f, 68f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -15.5f, -12.5f, -28f, -28f, -28f)
                close()
                moveToRelative(132f, 28f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -37.6f, 30.4f, -68f, 68f, -68f)
                reflectiveCurveToRelative(68f, 30.4f, 68f, 68f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -15.5f, -12.5f, -28f, -28f, -28f)
                reflectiveCurveToRelative(-28f, 12.5f, -28f, 28f)
                close()
            }
        }.build()
        return _FaceKissBeam!!
    }

@Suppress("ObjectPropertyName")
private var _FaceKissBeam: ImageVector? = null
