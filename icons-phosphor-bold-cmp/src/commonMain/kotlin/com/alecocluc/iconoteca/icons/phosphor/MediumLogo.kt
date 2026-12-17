package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MediumLogo: ImageVector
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
                moveTo(68f, 60f)
                arcToRelative(68f, 68f, 0f, true, false, 68f, 68f)
                arcTo(68.07f, 68.07f, 0f, false, false, 68f, 60f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 68f, 172f)
                close()
                moveTo(184f, 60f)
                curveToRelative(-23.63f, 0f, -36f, 34.21f, -36f, 68f)
                reflectiveCurveToRelative(12.37f, 68f, 36f, 68f)
                reflectiveCurveToRelative(36f, -34.21f, 36f, -68f)
                reflectiveCurveTo(207.63f, 60f, 184f, 60f)
                close()
                moveToRelative(0f, 111.87f)
                curveToRelative(-3.74f, -2.16f, -12f, -17.09f, -12f, -43.87f)
                reflectiveCurveToRelative(8.26f, -41.71f, 12f, -43.87f)
                curveToRelative(3.74f, 2.16f, 12f, 17.09f, 12f, 43.87f)
                reflectiveCurveTo(187.74f, 169.71f, 184f, 171.87f)
                close()
                moveTo(256f, 72f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _MediumLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MediumLogo: ImageVector? = null
