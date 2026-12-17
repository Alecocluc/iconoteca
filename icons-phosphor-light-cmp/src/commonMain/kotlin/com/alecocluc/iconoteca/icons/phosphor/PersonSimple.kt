package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PersonSimple: ImageVector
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
                moveTo(128f, 78f)
                arcTo(30f, 30f, 0f, true, false, 98f, 48f)
                arcTo(30f, 30f, 0f, false, false, 128f, 78f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 30f)
                close()
                moveTo(229.14f, 131.09f)
                arcToRelative(6f, 6f, 0f, false, true, -8.23f, 2f)
                curveToRelative(-0.37f, -0.21f, -36.49f, -21.43f, -86.91f, -23f)
                verticalLineToRelative(39.61f)
                lineTo(196.48f, 220f)
                arcToRelative(6f, 6f, 0f, false, true, -9f, 8f)
                lineTo(128f, 161f)
                lineTo(68.48f, 228f)
                arcToRelative(6f, 6f, 0f, false, true, -9f, -8f)
                lineTo(122f, 149.72f)
                verticalLineTo(110.11f)
                curveToRelative(-50.42f, 1.6f, -86.55f, 22.82f, -86.92f, 23f)
                arcToRelative(6f, 6f, 0f, false, true, -6.17f, -10.29f)
                curveTo(30.6f, 121.84f, 71f, 98f, 128f, 98f)
                reflectiveCurveToRelative(97.39f, 23.84f, 99.09f, 24.86f)
                arcTo(6f, 6f, 0f, false, true, 229.14f, 131.09f)
                close()
            }
        }.build()
        return _PersonSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimple: ImageVector? = null
