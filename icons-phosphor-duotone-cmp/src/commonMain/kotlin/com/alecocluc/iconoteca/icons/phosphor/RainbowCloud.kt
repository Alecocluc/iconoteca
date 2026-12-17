package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.RainbowCloud: ImageVector
    get() {
        if (_RainbowCloud != null) {
            return _RainbowCloud!!
        }
        _RainbowCloud = ImageVector.Builder(
            name = "RainbowCloud",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 160f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(152f)
                curveToRelative(-13.25f, 0f, -24f, -11.14f, -24f, -24.89f)
                reflectiveCurveToRelative(10.75f, -24.89f, 24f, -24.89f)
                arcToRelative(23.33f, 23.33f, 0f, false, true, 8.81f, 1.73f)
                arcTo(40f, 40f, 0f, false, true, 240f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 112f)
                arcToRelative(48.18f, 48.18f, 0f, false, false, -44.66f, 30.4f)
                arcToRelative(31f, 31f, 0f, false, false, -3.34f, -0.18f)
                curveToRelative(-17.65f, 0f, -32f, 14.76f, -32f, 32.89f)
                reflectiveCurveTo(134.35f, 208f, 152f, 208f)
                horizontalLineToRelative(48f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, -96f)
                close()
                moveToRelative(0f, 80f)
                horizontalLineTo(152f)
                curveToRelative(-8.82f, 0f, -16f, -7.58f, -16f, -16.89f)
                reflectiveCurveToRelative(7.18f, -16.89f, 16f, -16.89f)
                arcToRelative(15f, 15f, 0f, false, true, 5.78f, 1.14f)
                arcToRelative(8f, 8f, 0f, false, false, 10.87f, -5.81f)
                arcTo(32f, 32f, 0f, true, true, 200f, 192f)
                close()
                moveTo(24f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                arcTo(104f, 104f, 0f, false, true, 184.5f, 85.44f)
                arcToRelative(8f, 8f, 0f, false, true, -11.15f, 11.47f)
                arcTo(88f, 88f, 0f, false, false, 24f, 160f)
                close()
                moveToRelative(32f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                arcToRelative(72f, 72f, 0f, false, true, 114.6f, -58f)
                arcToRelative(8f, 8f, 0f, true, true, -9.47f, 12.89f)
                arcTo(56f, 56f, 0f, false, false, 56f, 160f)
                close()
                moveToRelative(61.57f, -23.35f)
                arcTo(24f, 24f, 0f, false, false, 88f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                arcToRelative(40f, 40f, 0f, false, true, 49.27f, -38.92f)
                arcToRelative(8f, 8f, 0f, true, true, -3.7f, 15.57f)
                close()
            }
        }.build()
        return _RainbowCloud!!
    }

@Suppress("ObjectPropertyName")
private var _RainbowCloud: ImageVector? = null
