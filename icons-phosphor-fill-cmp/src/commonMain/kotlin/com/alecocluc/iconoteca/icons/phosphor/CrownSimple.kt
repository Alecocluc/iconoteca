package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CrownSimple: ImageVector
    get() {
        if (_CrownSimple != null) {
            return _CrownSimple!!
        }
        _CrownSimple = ImageVector.Builder(
            name = "CrownSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247.37f, 89.15f)
                lineToRelative(-37f, 113.33f)
                arcToRelative(8f, 8f, 0f, false, true, -11.71f, 4.39f)
                curveToRelative(-0.23f, -0.14f, -25.8f, -14.87f, -70.68f, -14.87f)
                reflectiveCurveToRelative(-70.45f, 14.73f, -70.7f, 14.88f)
                arcToRelative(8f, 8f, 0f, false, true, -11.68f, -4.4f)
                lineTo(8.62f, 89.12f)
                arcTo(12.11f, 12.11f, 0f, false, true, 25.52f, 74.5f)
                lineToRelative(50.19f, 25f)
                lineToRelative(41.92f, -69.66f)
                arcToRelative(12.11f, 12.11f, 0f, false, true, 20.74f, 0f)
                lineToRelative(41.92f, 69.66f)
                lineToRelative(50.21f, -25f)
                arcToRelative(12.1f, 12.1f, 0f, false, true, 16.87f, 14.66f)
                close()
            }
        }.build()
        return _CrownSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CrownSimple: ImageVector? = null
