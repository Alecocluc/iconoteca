package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NyTimesLogo: ImageVector
    get() {
        if (_NyTimesLogo != null) {
            return _NyTimesLogo!!
        }
        _NyTimesLogo = ImageVector.Builder(
            name = "NyTimesLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 148f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 192f, 148f)
                close()
                moveToRelative(-4f, -40f)
                arcToRelative(11.84f, 11.84f, 0f, false, true, -5.07f, -1.13f)
                lineTo(118.25f, 76.69f)
                arcToRelative(68f, 68f, 0f, false, false, -57.83f, 59.89f)
                lineToRelative(65.93f, -35.17f)
                arcTo(12f, 12f, 0f, false, true, 144f, 112f)
                verticalLineToRelative(98.11f)
                arcToRelative(67.71f, 67.71f, 0f, false, false, 44.75f, -35.52f)
                arcToRelative(12f, 12f, 0f, true, true, 21.42f, 10.82f)
                arcToRelative(91.54f, 91.54f, 0f, false, true, -76f, 50.38f)
                arcTo(12.13f, 12.13f, 0f, false, true, 132f, 236f)
                curveToRelative(-0.35f, 0f, -0.68f, 0f, -1f, -0.05f)
                curveToRelative(-1f, 0f, -2f, 0.05f, -3f, 0.05f)
                arcTo(92f, 92f, 0f, false, true, 46.36f, 101.61f)
                arcTo(40f, 40f, 0f, false, true, 68f, 28f)
                arcToRelative(11.84f, 11.84f, 0f, false, true, 5.07f, 1.13f)
                lineToRelative(117.24f, 54.7f)
                arcTo(16f, 16f, 0f, false, false, 188f, 52f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, 80f)
                close()
                moveTo(80f, 192.12f)
                verticalLineTo(153.33f)
                lineToRelative(-17.39f, 9.28f)
                arcTo(68.13f, 68.13f, 0f, false, false, 80f, 192.12f)
                close()
                moveTo(120f, 132f)
                lineToRelative(-16f, 8.53f)
                verticalLineToRelative(67.08f)
                arcToRelative(67.1f, 67.1f, 0f, false, false, 16f, 3.9f)
                close()
                moveTo(86.5f, 61.88f)
                lineTo(65.69f, 52.17f)
                arcToRelative(16f, 16f, 0f, false, false, -5.58f, 29.74f)
                arcTo(92f, 92f, 0f, false, true, 86.5f, 61.88f)
                close()
            }
        }.build()
        return _NyTimesLogo!!
    }

@Suppress("ObjectPropertyName")
private var _NyTimesLogo: ImageVector? = null
