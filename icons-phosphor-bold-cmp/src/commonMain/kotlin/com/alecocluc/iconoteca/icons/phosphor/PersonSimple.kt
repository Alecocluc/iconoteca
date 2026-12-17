package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PersonSimple: ImageVector
    get() {
        if (_PersonSimple != null) {
            return _PersonSimple!!
        }
        _PersonSimple = ImageVector.Builder(
            name = "PersonSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 84f)
                arcTo(36f, 36f, 0f, true, false, 92f, 48f)
                arcTo(36f, 36f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 36f)
                close()
                moveTo(234.29f, 138.17f)
                arcToRelative(12f, 12f, 0f, false, true, -16.47f, 4.12f)
                curveToRelative(-0.32f, -0.19f, -32.37f, -18.92f, -77.82f, -21.88f)
                verticalLineToRelative(27f)
                lineTo(201f, 216f)
                arcTo(12f, 12f, 0f, true, true, 183f, 232f)
                lineToRelative(-55f, -61.91f)
                lineTo(73f, 232f)
                arcTo(12f, 12f, 0f, true, true, 55f, 216f)
                lineToRelative(61f, -68.59f)
                verticalLineToRelative(-27f)
                curveToRelative(-45.72f, 2.95f, -77.48f, 21.68f, -77.82f, 21.89f)
                arcToRelative(12f, 12f, 0f, true, true, -12.35f, -20.58f)
                curveTo(27.58f, 120.66f, 69.35f, 96f, 128f, 96f)
                reflectiveCurveToRelative(100.42f, 24.66f, 102.17f, 25.71f)
                arcTo(12f, 12f, 0f, false, true, 234.29f, 138.17f)
                close()
            }
        }.build()
        return _PersonSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimple: ImageVector? = null
