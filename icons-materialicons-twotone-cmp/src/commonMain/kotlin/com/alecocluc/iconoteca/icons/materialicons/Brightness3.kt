package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Brightness3: ImageVector
    get() {
        if (_Brightness3 != null) {
            return _Brightness3!!
        }
        _Brightness3 = ImageVector.Builder(
            name = "Brightness3",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12.7f, 4.91f)
                curveToRelative(1.46f, 2f, 2.3f, 4.46f, 2.3f, 7.09f)
                reflectiveCurveToRelative(-0.84f, 5.09f, -2.3f, 7.09f)
                arcTo(8f, 8f, 0f, false, false, 17f, 12f)
                arcToRelative(8f, 8f, 0f, false, false, -4.3f, -7.09f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                curveToRelative(-1.05f, 0f, -2.05f, 0.16f, -3f, 0.46f)
                curveToRelative(4.06f, 1.27f, 7f, 5.06f, 7f, 9.54f)
                curveToRelative(0f, 4.48f, -2.94f, 8.27f, -7f, 9.54f)
                curveToRelative(0.95f, 0.3f, 1.95f, 0.46f, 3f, 0.46f)
                curveToRelative(5.52f, 0f, 10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(14.52f, 2f, 9f, 2f)
                close()
                moveToRelative(3.7f, 17.09f)
                curveToRelative(1.46f, -2f, 2.3f, -4.46f, 2.3f, -7.09f)
                reflectiveCurveToRelative(-0.84f, -5.09f, -2.3f, -7.09f)
                arcTo(8f, 8f, 0f, false, true, 17f, 12f)
                arcToRelative(8f, 8f, 0f, false, true, -4.3f, 7.09f)
                close()
            }
        }.build()
        return _Brightness3!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness3: ImageVector? = null
