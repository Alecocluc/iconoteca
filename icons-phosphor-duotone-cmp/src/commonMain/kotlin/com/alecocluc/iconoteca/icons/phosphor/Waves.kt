package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Waves: ImageVector
    get() {
        if (_Waves != null) {
            return _Waves!!
        }
        _Waves = ImageVector.Builder(
            name = "Waves",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 72f)
                verticalLineTo(184f)
                reflectiveCurveToRelative(-16f, 16f, -48f, 16f)
                reflectiveCurveToRelative(-48f, -32f, -80f, -32f)
                reflectiveCurveToRelative(-48f, 16f, -48f, 16f)
                verticalLineTo(72f)
                reflectiveCurveTo(56f, 56f, 88f, 56f)
                reflectiveCurveToRelative(48f, 32f, 80f, 32f)
                reflectiveCurveTo(216f, 72f, 216f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.33f, 77.68f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.34f)
                curveTo(35.1f, 65.59f, 53.1f, 48f, 88f, 48f)
                curveToRelative(18.42f, 0f, 32.24f, 9.21f, 44.44f, 17.34f)
                curveTo(143.74f, 72.88f, 154.42f, 80f, 168f, 80f)
                arcToRelative(72.21f, 72.21f, 0f, false, false, 31.75f, -6.83f)
                arcToRelative(44.87f, 44.87f, 0f, false, false, 10.63f, -6.87f)
                arcToRelative(8f, 8f, 0f, false, true, 11.27f, 11.36f)
                curveTo(220.9f, 78.41f, 202.9f, 96f, 168f, 96f)
                curveToRelative(-18.42f, 0f, -32.24f, -9.21f, -44.44f, -17.34f)
                curveTo(112.26f, 71.12f, 101.58f, 64f, 88f, 64f)
                arcToRelative(72.21f, 72.21f, 0f, false, false, -31.75f, 6.83f)
                arcTo(44.87f, 44.87f, 0f, false, false, 45.62f, 77.7f)
                arcTo(8f, 8f, 0f, false, true, 34.33f, 77.68f)
                close()
                moveTo(210.38f, 122.3f)
                arcToRelative(44.87f, 44.87f, 0f, false, true, -10.63f, 6.87f)
                arcTo(72.21f, 72.21f, 0f, false, true, 168f, 136f)
                curveToRelative(-13.58f, 0f, -24.26f, -7.12f, -35.56f, -14.66f)
                curveTo(120.24f, 113.21f, 106.42f, 104f, 88f, 104f)
                curveToRelative(-34.9f, 0f, -52.9f, 17.59f, -53.65f, 18.34f)
                arcTo(8f, 8f, 0f, false, false, 45.62f, 133.7f)
                arcToRelative(44.87f, 44.87f, 0f, false, true, 10.63f, -6.87f)
                arcTo(72.21f, 72.21f, 0f, false, true, 88f, 120f)
                curveToRelative(13.58f, 0f, 24.26f, 7.12f, 35.56f, 14.66f)
                curveToRelative(12.2f, 8.13f, 26f, 17.34f, 44.44f, 17.34f)
                curveToRelative(34.9f, 0f, 52.9f, -17.59f, 53.65f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.27f, -11.36f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(44.87f, 44.87f, 0f, false, true, -10.63f, 6.87f)
                arcTo(72.21f, 72.21f, 0f, false, true, 168f, 192f)
                curveToRelative(-13.58f, 0f, -24.26f, -7.12f, -35.56f, -14.66f)
                curveTo(120.24f, 169.21f, 106.42f, 160f, 88f, 160f)
                curveToRelative(-34.9f, 0f, -52.9f, 17.59f, -53.65f, 18.34f)
                arcTo(8f, 8f, 0f, false, false, 45.62f, 189.7f)
                arcToRelative(44.87f, 44.87f, 0f, false, true, 10.63f, -6.87f)
                arcTo(72.21f, 72.21f, 0f, false, true, 88f, 176f)
                curveToRelative(13.58f, 0f, 24.26f, 7.12f, 35.56f, 14.66f)
                curveToRelative(12.2f, 8.13f, 26f, 17.34f, 44.44f, 17.34f)
                curveToRelative(34.9f, 0f, 52.9f, -17.59f, 53.65f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.27f, -11.36f)
                close()
            }
        }.build()
        return _Waves!!
    }

@Suppress("ObjectPropertyName")
private var _Waves: ImageVector? = null
