package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PersonSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 80f)
                arcTo(32f, 32f, 0f, true, false, 96f, 48f)
                arcTo(32f, 32f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 32f)
                close()
                moveTo(230.86f, 132.12f)
                arcToRelative(8f, 8f, 0f, false, true, -11f, 2.74f)
                curveToRelative(-0.35f, -0.21f, -35.11f, -20.59f, -83.88f, -22.67f)
                verticalLineTo(149f)
                lineToRelative(62f, 69.73f)
                arcToRelative(8f, 8f, 0f, true, true, -12f, 10.62f)
                lineTo(128f, 164f)
                lineTo(70f, 229.31f)
                arcToRelative(8f, 8f, 0f, true, true, -12f, -10.62f)
                lineTo(120f, 149f)
                verticalLineTo(112.18f)
                curveToRelative(-49f, 2.08f, -83.52f, 22.46f, -83.88f, 22.68f)
                arcToRelative(8f, 8f, 0f, false, true, -8.24f, -13.72f)
                curveTo(29.6f, 120.11f, 70.45f, 96f, 128f, 96f)
                reflectiveCurveToRelative(98.4f, 24.11f, 100.12f, 25.14f)
                arcTo(8f, 8f, 0f, false, true, 230.86f, 132.12f)
                close()
            }
        }.build()
        return _PersonSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimple: ImageVector? = null
