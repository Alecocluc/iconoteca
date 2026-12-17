package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileXls: ImageVector
    get() {
        if (_FileXls != null) {
            return _FileXls!!
        }
        _FileXls = ImageVector.Builder(
            name = "FileXls",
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
                moveTo(156f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(20f)
                arcTo(8f, 8f, 0f, false, true, 156f, 208f)
                close()
                moveTo(92.65f, 145.49f)
                arcToRelative(8f, 8f, 0f, false, false, -11.16f, 1.86f)
                lineTo(68f, 166.24f)
                lineTo(54.51f, 147.35f)
                arcToRelative(8f, 8f, 0f, true, false, -13f, 9.3f)
                lineTo(58.17f, 180f)
                lineTo(41.49f, 203.35f)
                arcToRelative(8f, 8f, 0f, false, false, 13f, 9.3f)
                lineTo(68f, 193.76f)
                lineToRelative(13.49f, 18.89f)
                arcToRelative(8f, 8f, 0f, false, false, 13f, -9.3f)
                lineTo(77.83f, 180f)
                lineToRelative(16.68f, -23.35f)
                arcTo(8f, 8f, 0f, false, false, 92.65f, 145.49f)
                close()
                moveToRelative(98.94f, 25.82f)
                curveToRelative(-4f, -1.16f, -8.14f, -2.35f, -10.45f, -3.84f)
                curveToRelative(-1.25f, -0.82f, -1.23f, -1f, -1.12f, -1.9f)
                arcToRelative(4.54f, 4.54f, 0f, false, true, 2f, -3.67f)
                curveToRelative(4.6f, -3.12f, 15.34f, -1.73f, 19.82f, -0.56f)
                arcToRelative(8f, 8f, 0f, false, false, 4.07f, -15.48f)
                curveToRelative(-2.11f, -0.55f, -21f, -5.22f, -32.83f, 2.76f)
                arcToRelative(20.58f, 20.58f, 0f, false, false, -8.95f, 14.94f)
                curveToRelative(-2f, 15.89f, 13.65f, 20.42f, 23f, 23.12f)
                curveToRelative(12.06f, 3.49f, 13.12f, 4.92f, 12.78f, 7.59f)
                curveToRelative(-0.31f, 2.41f, -1.26f, 3.33f, -2.15f, 3.93f)
                curveToRelative(-4.6f, 3.06f, -15.16f, 1.56f, -19.54f, 0.35f)
                arcTo(8f, 8f, 0f, false, false, 173.93f, 214f)
                arcToRelative(60.63f, 60.63f, 0f, false, false, 15.19f, 2f)
                curveToRelative(5.82f, 0f, 12.3f, -1f, 17.49f, -4.46f)
                arcToRelative(20.81f, 20.81f, 0f, false, false, 9.18f, -15.23f)
                curveTo(218f, 179f, 201.48f, 174.17f, 191.59f, 171.31f)
                close()
                moveTo(40f, 112f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineToRelative(56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                verticalLineTo(96f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                horizontalLineTo(56f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(160f, 80f)
                horizontalLineToRelative(28.68f)
                lineTo(160f, 51.31f)
                close()
            }
        }.build()
        return _FileXls!!
    }

@Suppress("ObjectPropertyName")
private var _FileXls: ImageVector? = null
