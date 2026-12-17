package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Cake: ImageVector
    get() {
        if (_Cake != null) {
            return _Cake!!
        }
        _Cake = ImageVector.Builder(
            name = "Cake",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 48f)
                curveToRelative(0f, -24f, 24f, -40f, 24f, -40f)
                reflectiveCurveToRelative(24f, 16f, 24f, 40f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                close()
                moveTo(208f, 96f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(23.33f)
                curveToRelative(0f, 17.44f, 13.67f, 32.18f, 31.1f, 32.66f)
                arcTo(32f, 32f, 0f, false, false, 96f, 136f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                arcToRelative(32f, 32f, 0f, false, false, 32.9f, 32f)
                curveToRelative(17.43f, -0.48f, 31.1f, -15.22f, 31.1f, -32.66f)
                verticalLineTo(112f)
                arcTo(16f, 16f, 0f, false, false, 208f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 112f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(136f)
                verticalLineTo(79f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, 24f, -31f)
                curveToRelative(0f, -28f, -26.44f, -45.91f, -27.56f, -46.66f)
                arcToRelative(8f, 8f, 0f, false, false, -8.88f, 0f)
                curveTo(122.44f, 2.09f, 96f, 20f, 96f, 48f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, 24f, 31f)
                verticalLineToRelative(9f)
                horizontalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineToRelative(23.33f)
                arcToRelative(40.84f, 40.84f, 0f, false, false, 8f, 24.24f)
                verticalLineTo(200f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(200f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(159.57f)
                arcToRelative(40.84f, 40.84f, 0f, false, false, 8f, -24.24f)
                close()
                moveTo(112f, 48f)
                curveToRelative(0f, -13.57f, 10f, -24.46f, 16f, -29.79f)
                curveToRelative(6f, 5.33f, 16f, 16.22f, 16f, 29.79f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                close()
                moveTo(40f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(23.33f)
                curveToRelative(0f, 13.25f, -10.46f, 24.31f, -23.32f, 24.66f)
                arcTo(24f, 24f, 0f, false, true, 168f, 136f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, -24.68f, 24f)
                curveTo(50.46f, 159.64f, 40f, 148.58f, 40f, 135.33f)
                close()
                moveToRelative(160f, 96f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(172.56f)
                arcTo(38.77f, 38.77f, 0f, false, false, 62.88f, 176f)
                arcToRelative(39.69f, 39.69f, 0f, false, false, 29f, -11.31f)
                arcTo(40.36f, 40.36f, 0f, false, false, 96f, 160f)
                arcToRelative(40f, 40f, 0f, false, false, 64f, 0f)
                arcToRelative(40.36f, 40.36f, 0f, false, false, 4.13f, 4.67f)
                arcTo(39.67f, 39.67f, 0f, false, false, 192f, 176f)
                curveToRelative(0.38f, 0f, 0.76f, 0f, 1.14f, 0f)
                arcTo(38.77f, 38.77f, 0f, false, false, 208f, 172.56f)
                verticalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 200f, 208f)
                close()
            }
        }.build()
        return _Cake!!
    }

@Suppress("ObjectPropertyName")
private var _Cake: ImageVector? = null
