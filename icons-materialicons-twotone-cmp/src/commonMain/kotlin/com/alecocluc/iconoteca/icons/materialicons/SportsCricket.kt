package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SportsCricket: ImageVector
    get() {
        if (_SportsCricket != null) {
            return _SportsCricket!!
        }
        _SportsCricket = ImageVector.Builder(
            name = "SportsCricket",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(4.414f, 7.84f)
                lineToRelative(1.421f, -1.422f)
                lineToRelative(7.085f, 7.085f)
                lineToRelative(-1.42f, 1.422f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.04f, 12.79f)
                lineToRelative(-8.5f, -8.5f)
                curveTo(6.35f, 4.1f, 6.09f, 4f, 5.83f, 4f)
                reflectiveCurveToRelative(-0.51f, 0.1f, -0.7f, 0.29f)
                lineTo(2.29f, 7.13f)
                curveToRelative(-0.39f, 0.39f, -0.39f, 1.03f, 0f, 1.42f)
                lineToRelative(8.5f, 8.5f)
                curveToRelative(0.2f, 0.2f, 0.45f, 0.29f, 0.71f, 0.29f)
                curveToRelative(0.26f, 0f, 0.51f, -0.1f, 0.71f, -0.29f)
                lineToRelative(2.83f, -2.83f)
                curveToRelative(0.39f, -0.4f, 0.39f, -1.04f, 0f, -1.43f)
                close()
                moveToRelative(-3.54f, 2.13f)
                lineTo(4.41f, 7.83f)
                lineToRelative(1.42f, -1.42f)
                lineToRelative(7.09f, 7.09f)
                lineToRelative(-1.42f, 1.42f)
                close()
                moveToRelative(2.841f, 2.836f)
                lineToRelative(1.414f, -1.414f)
                lineToRelative(4.243f, 4.243f)
                lineToRelative(-1.414f, 1.414f)
                close()
                moveTo(18.5f, 2f)
                curveTo(16.57f, 2f, 15f, 3.57f, 15f, 5.5f)
                reflectiveCurveTo(16.57f, 9f, 18.5f, 9f)
                reflectiveCurveTo(22f, 7.43f, 22f, 5.5f)
                reflectiveCurveTo(20.43f, 2f, 18.5f, 2f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(17.67f, 4f, 18.5f, 4f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(19.33f, 7f, 18.5f, 7f)
                close()
            }
        }.build()
        return _SportsCricket!!
    }

@Suppress("ObjectPropertyName")
private var _SportsCricket: ImageVector? = null
