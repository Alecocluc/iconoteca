package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SmileySad: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveTo(80f, 108f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 80f, 108f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 108f)
                close()
                moveToRelative(-1.08f, 64f)
                arcToRelative(8f, 8f, 0f, true, true, -13.84f, 8f)
                curveToRelative(-7.47f, -12.91f, -19.21f, -20f, -33.08f, -20f)
                reflectiveCurveToRelative(-25.61f, 7.1f, -33.08f, 20f)
                arcToRelative(8f, 8f, 0f, true, true, -13.84f, -8f)
                curveToRelative(10.29f, -17.79f, 27.39f, -28f, 46.92f, -28f)
                reflectiveCurveTo(164.63f, 154.2f, 174.92f, 172f)
                close()
            }
        }.build()
        return _SmileySad!!
    }

@Suppress("ObjectPropertyName")
private var _SmileySad: ImageVector? = null
