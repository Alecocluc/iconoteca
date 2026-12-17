package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileSql: ImageVector
    get() {
        if (_FileSql != null) {
            return _FileSql!!
        }
        _FileSql = ImageVector.Builder(
            name = "FileSql",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 88f)
                horizontalLineTo(152f)
                verticalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 120f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcTo(8f, 8f, 0f, false, false, 48f, 120f)
                close()
                moveTo(160f, 51.31f)
                lineTo(188.69f, 80f)
                horizontalLineTo(160f)
                close()
                moveTo(228f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(20f)
                arcTo(8f, 8f, 0f, false, true, 228f, 208f)
                close()
                moveTo(91.82f, 196.31f)
                arcToRelative(20.82f, 20.82f, 0f, false, true, -9.19f, 15.23f)
                curveTo(77.44f, 215f, 71f, 216f, 65.14f, 216f)
                arcTo(60.72f, 60.72f, 0f, false, true, 50f, 214f)
                arcToRelative(8f, 8f, 0f, false, true, 4.3f, -15.41f)
                curveToRelative(4.38f, 1.2f, 14.95f, 2.7f, 19.55f, -0.36f)
                curveToRelative(0.89f, -0.59f, 1.83f, -1.52f, 2.14f, -3.93f)
                curveToRelative(0.35f, -2.67f, -0.71f, -4.1f, -12.78f, -7.59f)
                curveToRelative(-9.35f, -2.7f, -25f, -7.23f, -23f, -23.11f)
                arcToRelative(20.55f, 20.55f, 0f, false, true, 9f, -14.95f)
                curveToRelative(11.84f, -8f, 30.72f, -3.31f, 32.83f, -2.76f)
                arcToRelative(8f, 8f, 0f, false, true, -4.08f, 15.48f)
                curveToRelative(-4.49f, -1.17f, -15.22f, -2.56f, -19.82f, 0.56f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -2f, 3.67f)
                curveToRelative(-0.12f, 0.9f, -0.14f, 1.08f, 1.12f, 1.9f)
                curveToRelative(2.31f, 1.49f, 6.44f, 2.68f, 10.45f, 3.84f)
                curveTo(77.5f, 174.17f, 94.06f, 179f, 91.82f, 196.31f)
                close()
                moveToRelative(71f, 3.23f)
                arcTo(39.05f, 39.05f, 0f, false, false, 168f, 180f)
                curveToRelative(0f, -19.85f, -14.35f, -36f, -32f, -36f)
                reflectiveCurveToRelative(-32f, 16.15f, -32f, 36f)
                reflectiveCurveToRelative(14.35f, 36f, 32f, 36f)
                arcToRelative(29.18f, 29.18f, 0f, false, false, 15.9f, -4.78f)
                lineToRelative(2.44f, 2.44f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, -11.32f)
                close()
                moveTo(136f, 200f)
                curveToRelative(-8.82f, 0f, -16f, -9f, -16f, -20f)
                reflectiveCurveToRelative(7.18f, -20f, 16f, -20f)
                reflectiveCurveToRelative(16f, 9f, 16f, 20f)
                arcToRelative(24.41f, 24.41f, 0f, false, true, -1.18f, 7.51f)
                lineToRelative(-1.17f, -1.17f)
                arcToRelative(8f, 8f, 0f, true, false, -11.31f, 11.32f)
                lineToRelative(1.68f, 1.67f)
                arcTo(12.93f, 12.93f, 0f, false, true, 136f, 200f)
                close()
            }
        }.build()
        return _FileSql!!
    }

@Suppress("ObjectPropertyName")
private var _FileSql: ImageVector? = null
