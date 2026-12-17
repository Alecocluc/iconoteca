package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Flag: ImageVector
    get() {
        if (_Flag != null) {
            return _Flag!!
        }
        _Flag = ImageVector.Builder(
            name = "Flag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(168f)
                curveToRelative(-64f, 55.43f, -112f, -55.43f, -176f, 0f)
                verticalLineTo(48f)
                curveTo(104f, -7.43f, 152f, 103.43f, 216f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.76f, 42f)
                arcTo(8f, 8f, 0f, false, false, 32f, 48f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(171.77f)
                curveToRelative(26.79f, -21.16f, 49.87f, -9.75f, 76.45f, 3.41f)
                curveToRelative(16.4f, 8.11f, 34.06f, 16.85f, 53f, 16.85f)
                curveToRelative(13.93f, 0f, 28.54f, -4.75f, 43.82f, -18f)
                arcToRelative(8f, 8f, 0f, false, false, 2.76f, -6f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 210.76f, 42f)
                curveToRelative(-28f, 24.23f, -51.72f, 12.49f, -79.21f, -1.12f)
                curveTo(103.07f, 26.76f, 70.78f, 10.79f, 34.76f, 42f)
                close()
                moveTo(208f, 164.25f)
                curveToRelative(-26.79f, 21.16f, -49.87f, 9.74f, -76.45f, -3.41f)
                curveToRelative(-25f, -12.35f, -52.81f, -26.13f, -83.55f, -8.4f)
                verticalLineTo(51.79f)
                curveToRelative(26.79f, -21.16f, 49.87f, -9.75f, 76.45f, 3.4f)
                curveToRelative(25f, 12.35f, 52.82f, 26.13f, 83.55f, 8.4f)
                close()
            }
        }.build()
        return _Flag!!
    }

@Suppress("ObjectPropertyName")
private var _Flag: ImageVector? = null
