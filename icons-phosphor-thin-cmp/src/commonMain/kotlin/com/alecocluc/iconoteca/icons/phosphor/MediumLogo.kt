package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MediumLogo: ImageVector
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
                moveTo(72f, 68f)
                arcToRelative(60f, 60f, 0f, true, false, 60f, 60f)
                arcTo(60.07f, 60.07f, 0f, false, false, 72f, 68f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(52f, 52f, 0f, true, true, 52f, -52f)
                arcTo(52.06f, 52.06f, 0f, false, true, 72f, 180f)
                close()
                moveTo(184f, 68f)
                curveToRelative(-16f, 0f, -28f, 25.79f, -28f, 60f)
                reflectiveCurveToRelative(12f, 60f, 28f, 60f)
                reflectiveCurveToRelative(28f, -25.79f, 28f, -60f)
                reflectiveCurveTo(200f, 68f, 184f, 68f)
                close()
                moveToRelative(0f, 112f)
                curveToRelative(-9.46f, 0f, -20f, -21.36f, -20f, -52f)
                reflectiveCurveToRelative(10.54f, -52f, 20f, -52f)
                reflectiveCurveToRelative(20f, 21.36f, 20f, 52f)
                reflectiveCurveTo(193.46f, 180f, 184f, 180f)
                close()
                moveTo(244f, 72f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _MediumLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MediumLogo: ImageVector? = null
