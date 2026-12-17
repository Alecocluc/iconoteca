package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MediumLogo: ImageVector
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
            ) {
                moveTo(136f, 128f)
                arcTo(64f, 64f, 0f, true, true, 72f, 64f)
                arcTo(64.07f, 64.07f, 0f, false, true, 136f, 128f)
                close()
                moveToRelative(48f, -64f)
                curveToRelative(-5.68f, 0f, -16.4f, 2.76f, -24.32f, 21.25f)
                curveTo(154.73f, 96.8f, 152f, 112f, 152f, 128f)
                reflectiveCurveToRelative(2.73f, 31.2f, 7.68f, 42.75f)
                curveTo(167.6f, 189.24f, 178.32f, 192f, 184f, 192f)
                reflectiveCurveToRelative(16.4f, -2.76f, 24.32f, -21.25f)
                curveTo(213.27f, 159.2f, 216f, 144f, 216f, 128f)
                reflectiveCurveToRelative(-2.73f, -31.2f, -7.68f, -42.75f)
                curveTo(200.4f, 66.76f, 189.68f, 64f, 184f, 64f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, false, 240f, 64f)
                close()
            }
        }.build()
        return _MediumLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MediumLogo: ImageVector? = null
