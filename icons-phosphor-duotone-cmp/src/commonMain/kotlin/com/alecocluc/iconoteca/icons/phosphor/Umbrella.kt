package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Umbrella: ImageVector
    get() {
        if (_Umbrella != null) {
            return _Umbrella!!
        }
        _Umbrella = ImageVector.Builder(
            name = "Umbrella",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                reflectiveCurveTo(88f, 64f, 88f, 136f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8.71f)
                arcTo(104.21f, 104.21f, 0f, false, true, 128f, 32f)
                close()
                moveToRelative(104f, 95.29f)
                arcTo(104.21f, 104.21f, 0f, false, false, 128f, 32f)
                reflectiveCurveToRelative(40f, 32f, 40f, 104f)
                horizontalLineToRelative(56f)
                arcTo(8f, 8f, 0f, false, false, 232f, 127.29f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 126.63f)
                arcTo(112.44f, 112.44f, 0f, false, false, 51.75f, 53.75f)
                arcToRelative(111.56f, 111.56f, 0f, false, false, -35.7f, 72.88f)
                arcTo(16f, 16f, 0f, false, false, 32f, 144f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(56f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                verticalLineTo(144f)
                horizontalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -17.37f)
                close()
                moveTo(32f, 128f)
                lineToRelative(0f, 0f)
                arcToRelative(96.15f, 96.15f, 0f, false, true, 76.2f, -85.89f)
                curveTo(96.48f, 58f, 81.85f, 86.11f, 80.17f, 128f)
                close()
                moveToRelative(64.15f, 0f)
                curveToRelative(1.39f, -30.77f, 10.53f, -52.81f, 18.3f, -66.24f)
                arcTo(106.44f, 106.44f, 0f, false, true, 128f, 43.16f)
                arcToRelative(106.31f, 106.31f, 0f, false, true, 13.52f, 18.6f)
                curveTo(154.8f, 84.7f, 159f, 109.28f, 159.82f, 128f)
                close()
                moveToRelative(79.65f, 0f)
                curveToRelative(-1.68f, -41.89f, -16.31f, -70f, -28f, -85.94f)
                arcTo(96.07f, 96.07f, 0f, false, true, 224f, 128f)
                close()
            }
        }.build()
        return _Umbrella!!
    }

@Suppress("ObjectPropertyName")
private var _Umbrella: ImageVector? = null
