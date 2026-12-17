package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MediumLogo: ImageVector
    get() {
        if (_MediumLogo != null) {
            return _MediumLogo!!
        }
        _MediumLogo = ImageVector.Builder(
            name = "MediumLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 128f)
                arcTo(56f, 56f, 0f, true, true, 72f, 72f)
                arcTo(56f, 56f, 0f, false, true, 128f, 128f)
                close()
                moveToRelative(56f, -56f)
                curveToRelative(-13.25f, 0f, -24f, 25.07f, -24f, 56f)
                reflectiveCurveToRelative(10.75f, 56f, 24f, 56f)
                reflectiveCurveToRelative(24f, -25.07f, 24f, -56f)
                reflectiveCurveTo(197.25f, 72f, 184f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 64f)
                arcToRelative(64f, 64f, 0f, true, false, 64f, 64f)
                arcTo(64.07f, 64.07f, 0f, false, false, 72f, 64f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(48f, 48f, 0f, true, true, 48f, -48f)
                arcTo(48.05f, 48.05f, 0f, false, true, 72f, 176f)
                close()
                moveTo(184f, 64f)
                curveToRelative(-5.68f, 0f, -16.4f, 2.76f, -24.32f, 21.25f)
                curveTo(154.73f, 96.8f, 152f, 112f, 152f, 128f)
                reflectiveCurveToRelative(2.73f, 31.2f, 7.68f, 42.75f)
                curveTo(167.6f, 189.24f, 178.32f, 192f, 184f, 192f)
                reflectiveCurveToRelative(16.4f, -2.76f, 24.32f, -21.25f)
                curveTo(213.27f, 159.2f, 216f, 144f, 216f, 128f)
                reflectiveCurveToRelative(-2.73f, -31.2f, -7.68f, -42.75f)
                curveTo(200.4f, 66.76f, 189.68f, 64f, 184f, 64f)
                close()
                moveToRelative(0f, 112f)
                curveToRelative(-5.64f, 0f, -16f, -18.22f, -16f, -48f)
                reflectiveCurveToRelative(10.36f, -48f, 16f, -48f)
                reflectiveCurveToRelative(16f, 18.22f, 16f, 48f)
                reflectiveCurveTo(189.64f, 176f, 184f, 176f)
                close()
                moveTo(248f, 72f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _MediumLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MediumLogo: ImageVector? = null
