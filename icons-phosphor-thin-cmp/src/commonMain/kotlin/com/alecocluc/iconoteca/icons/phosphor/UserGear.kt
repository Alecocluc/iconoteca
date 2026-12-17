package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UserGear: ImageVector
    get() {
        if (_UserGear != null) {
            return _UserGear!!
        }
        _UserGear = ImageVector.Builder(
            name = "UserGear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(133.17f, 158.84f)
                arcToRelative(64f, 64f, 0f, true, false, -50.34f, 0f)
                curveToRelative(-23.76f, 5.46f, -45.18f, 18.69f, -61.89f, 38.59f)
                arcToRelative(4f, 4f, 0f, true, false, 6.12f, 5.14f)
                curveTo(48f, 177.7f, 76.7f, 164f, 108f, 164f)
                reflectiveCurveToRelative(60f, 13.7f, 80.94f, 38.57f)
                arcToRelative(4f, 4f, 0f, false, false, 6.12f, -5.14f)
                curveTo(178.35f, 177.53f, 156.93f, 164.3f, 133.17f, 158.84f)
                close()
                moveTo(52f, 100f)
                arcToRelative(56f, 56f, 0f, true, true, 56f, 56f)
                arcTo(56.06f, 56.06f, 0f, false, true, 52f, 100f)
                close()
                moveToRelative(190.25f, 46.54f)
                lineTo(235f, 142.33f)
                arcToRelative(19.78f, 19.78f, 0f, false, false, 0f, -12.66f)
                lineToRelative(7.29f, -4.21f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -6.92f)
                lineToRelative(-7.31f, 4.21f)
                arcTo(20f, 20f, 0f, false, false, 220f, 116.4f)
                verticalLineTo(108f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(8.4f)
                arcToRelative(20f, 20f, 0f, false, false, -10.94f, 6.35f)
                lineToRelative(-7.31f, -4.21f)
                arcToRelative(4f, 4f, 0f, true, false, -4f, 6.92f)
                lineToRelative(7.29f, 4.21f)
                arcToRelative(19.78f, 19.78f, 0f, false, false, 0f, 12.66f)
                lineToRelative(-7.29f, 4.21f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, 7.46f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 2f, -0.54f)
                lineToRelative(7.31f, -4.21f)
                arcTo(20f, 20f, 0f, false, false, 212f, 155.6f)
                verticalLineTo(164f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-8.4f)
                arcToRelative(20f, 20f, 0f, false, false, 10.94f, -6.35f)
                lineToRelative(7.31f, 4.21f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 2f, 0.54f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, -7.46f)
                close()
                moveTo(216f, 148f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 216f, 148f)
                close()
            }
        }.build()
        return _UserGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserGear: ImageVector? = null
