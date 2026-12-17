package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MediumLogo: ImageVector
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
                moveTo(72f, 66f)
                arcToRelative(62f, 62f, 0f, true, false, 62f, 62f)
                arcTo(62.07f, 62.07f, 0f, false, false, 72f, 66f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(50f, 50f, 0f, true, true, 50f, -50f)
                arcTo(50.06f, 50.06f, 0f, false, true, 72f, 178f)
                close()
                moveTo(184f, 66f)
                curveToRelative(-17.1f, 0f, -30f, 26.65f, -30f, 62f)
                reflectiveCurveToRelative(12.9f, 62f, 30f, 62f)
                reflectiveCurveToRelative(30f, -26.65f, 30f, -62f)
                reflectiveCurveTo(201.1f, 66f, 184f, 66f)
                close()
                moveToRelative(0f, 112f)
                curveToRelative(-7.34f, 0f, -18f, -19.48f, -18f, -50f)
                reflectiveCurveToRelative(10.66f, -50f, 18f, -50f)
                reflectiveCurveToRelative(18f, 19.48f, 18f, 50f)
                reflectiveCurveTo(191.34f, 178f, 184f, 178f)
                close()
                moveTo(246f, 72f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _MediumLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MediumLogo: ImageVector? = null
