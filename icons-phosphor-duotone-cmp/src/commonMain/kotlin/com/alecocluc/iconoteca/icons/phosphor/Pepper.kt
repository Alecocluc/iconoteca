package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Pepper: ImageVector
    get() {
        if (_Pepper != null) {
            return _Pepper!!
        }
        _Pepper = ImageVector.Builder(
            name = "Pepper",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(214.83f, 92.58f)
                lineTo(192f, 104f)
                lineTo(160f, 88f)
                lineToRelative(-32f, 16f)
                lineTo(105.17f, 92.58f)
                arcToRelative(56f, 56f, 0f, false, true, 109.66f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(167.27f, 40.42f)
                arcTo(40.06f, 40.06f, 0f, false, false, 128f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(24f, 24f, 0f, false, true, 22.85f, 16.66f)
                arcTo(64.08f, 64.08f, 0f, false, false, 96f, 104f)
                curveToRelative(0f, 46.75f, -25.75f, 78f, -76.53f, 93f)
                arcToRelative(16f, 16f, 0f, false, false, 1.77f, 31.13f)
                arcTo(264.8f, 264.8f, 0f, false, false, 66.75f, 232f)
                curveToRelative(40.78f, 0f, 86.16f, -9.15f, 117.53f, -35.46f)
                curveTo(210.64f, 174.44f, 224f, 143.3f, 224f, 104f)
                horizontalLineToRelative(0f)
                arcTo(64.07f, 64.07f, 0f, false, false, 167.27f, 40.42f)
                close()
                moveTo(160f, 56f)
                arcToRelative(48.07f, 48.07f, 0f, false, true, 45.37f, 32.37f)
                lineTo(192f, 95f)
                lineTo(163.58f, 80.83f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(128f, 95f)
                lineToRelative(-13.37f, -6.68f)
                arcTo(48.08f, 48.08f, 0f, false, true, 160f, 56f)
                close()
                moveToRelative(14f, 128.3f)
                curveToRelative(-18f, 15.07f, -43.6f, 25.26f, -74.12f, 29.47f)
                arcTo(254.41f, 254.41f, 0f, false, true, 24f, 212.37f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(0f)
                curveToRelative(57.23f, -16.87f, 87.63f, -54f, 88f, -107.42f)
                lineToRelative(12.44f, 6.22f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineTo(160f, 96.93f)
                lineToRelative(28.42f, 14.21f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineToRelative(12.41f, -6.2f)
                curveTo(207.78f, 138.84f, 196.35f, 165.54f, 174f, 184.29f)
                close()
            }
        }.build()
        return _Pepper!!
    }

@Suppress("ObjectPropertyName")
private var _Pepper: ImageVector? = null
