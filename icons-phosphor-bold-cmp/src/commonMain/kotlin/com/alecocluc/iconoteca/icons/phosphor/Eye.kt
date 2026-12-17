package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Eye: ImageVector
    get() {
        if (_Eye != null) {
            return _Eye!!
        }
        _Eye = ImageVector.Builder(
            name = "Eye",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 123.13f)
                curveToRelative(-0.37f, -0.81f, -9.13f, -20.26f, -28.48f, -39.61f)
                curveTo(196.63f, 57.67f, 164f, 44f, 128f, 44f)
                reflectiveCurveTo(59.37f, 57.67f, 33.51f, 83.52f)
                curveTo(14.16f, 102.87f, 5.4f, 122.32f, 5f, 123.13f)
                arcToRelative(12.08f, 12.08f, 0f, false, false, 0f, 9.75f)
                curveToRelative(0.37f, 0.82f, 9.13f, 20.26f, 28.49f, 39.61f)
                curveTo(59.37f, 198.34f, 92f, 212f, 128f, 212f)
                reflectiveCurveToRelative(68.63f, -13.66f, 94.48f, -39.51f)
                curveToRelative(19.36f, -19.35f, 28.12f, -38.79f, 28.49f, -39.61f)
                arcTo(12.08f, 12.08f, 0f, false, false, 251f, 123.13f)
                close()
                moveToRelative(-46.06f, 33f)
                curveTo(183.47f, 177.27f, 157.59f, 188f, 128f, 188f)
                reflectiveCurveToRelative(-55.47f, -10.73f, -76.91f, -31.88f)
                arcTo(130.36f, 130.36f, 0f, false, true, 29.52f, 128f)
                arcTo(130.45f, 130.45f, 0f, false, true, 51.09f, 99.89f)
                curveTo(72.54f, 78.73f, 98.41f, 68f, 128f, 68f)
                reflectiveCurveToRelative(55.46f, 10.73f, 76.91f, 31.89f)
                arcTo(130.36f, 130.36f, 0f, false, true, 226.48f, 128f)
                arcTo(130.45f, 130.45f, 0f, false, true, 204.91f, 156.12f)
                close()
                moveTo(128f, 84f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 148f)
                close()
            }
        }.build()
        return _Eye!!
    }

@Suppress("ObjectPropertyName")
private var _Eye: ImageVector? = null
