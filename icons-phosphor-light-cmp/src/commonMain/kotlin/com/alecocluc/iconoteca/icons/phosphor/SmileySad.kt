package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SmileySad: ImageVector
    get() {
        if (_SmileySad != null) {
            return _SmileySad!!
        }
        _SmileySad = ImageVector.Builder(
            name = "SmileySad",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(82f, 108f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 82f, 108f)
                close()
                moveToRelative(92f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 174f, 108f)
                close()
                moveToRelative(-0.81f, 65f)
                arcToRelative(6f, 6f, 0f, false, true, -10.38f, 6f)
                curveToRelative(-7.84f, -13.54f, -20.2f, -21f, -34.81f, -21f)
                reflectiveCurveToRelative(-27f, 7.46f, -34.81f, 21f)
                arcToRelative(6f, 6f, 0f, false, true, -5.2f, 3f)
                arcToRelative(5.9f, 5.9f, 0f, false, true, -3f, -0.81f)
                arcTo(6f, 6f, 0f, false, true, 82.81f, 173f)
                curveToRelative(9.92f, -17.16f, 26.39f, -27f, 45.19f, -27f)
                reflectiveCurveTo(163.27f, 155.84f, 173.19f, 173f)
                close()
            }
        }.build()
        return _SmileySad!!
    }

@Suppress("ObjectPropertyName")
private var _SmileySad: ImageVector? = null
