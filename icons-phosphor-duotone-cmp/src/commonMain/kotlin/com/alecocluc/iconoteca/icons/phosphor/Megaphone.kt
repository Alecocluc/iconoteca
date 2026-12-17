package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Megaphone: ImageVector
    get() {
        if (_Megaphone != null) {
            return _Megaphone!!
        }
        _Megaphone = ImageVector.Builder(
            name = "Megaphone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 120f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(152f)
                verticalLineTo(80f)
                horizontalLineToRelative(40f)
                arcTo(40f, 40f, 0f, false, true, 232f, 120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 120f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, -48f, -48f)
                horizontalLineTo(152.2f)
                curveToRelative(-2.91f, -0.17f, -53.62f, -3.74f, -101.91f, -44.24f)
                arcTo(16f, 16f, 0f, false, false, 24f, 40f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 26.29f, 12.25f)
                curveToRelative(37.77f, -31.68f, 77f, -40.76f, 93.71f, -43.3f)
                verticalLineToRelative(31.72f)
                arcTo(16f, 16f, 0f, false, false, 151.12f, 214f)
                lineToRelative(11f, 7.33f)
                arcTo(16f, 16f, 0f, false, false, 186.5f, 212f)
                lineToRelative(11.77f, -44.36f)
                arcTo(48.07f, 48.07f, 0f, false, false, 240f, 120f)
                close()
                moveTo(40f, 199.93f)
                verticalLineTo(40f)
                horizontalLineToRelative(0f)
                curveToRelative(42.81f, 35.91f, 86.63f, 45f, 104f, 47.24f)
                verticalLineToRelative(65.48f)
                curveTo(126.65f, 155f, 82.84f, 164.07f, 40f, 199.93f)
                close()
                moveToRelative(131f, 8f)
                lineToRelative(0f, 0.11f)
                lineToRelative(-11f, -7.33f)
                verticalLineTo(168f)
                horizontalLineToRelative(21.6f)
                close()
                moveTo(192f, 152f)
                horizontalLineTo(160f)
                verticalLineTo(88f)
                horizontalLineToRelative(32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                close()
            }
        }.build()
        return _Megaphone!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone: ImageVector? = null
