package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileTsx: ImageVector
    get() {
        if (_FileTsx != null) {
            return _FileTsx!!
        }
        _FileTsx = ImageVector.Builder(
            name = "FileTsx",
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
                moveTo(214.51f, 156.65f)
                lineTo(197.83f, 180f)
                lineToRelative(16.68f, 23.35f)
                arcToRelative(8f, 8f, 0f, false, true, -13f, 9.3f)
                lineTo(188f, 193.76f)
                lineToRelative(-13.49f, 18.89f)
                arcToRelative(8f, 8f, 0f, true, true, -13f, -9.3f)
                lineTo(178.17f, 180f)
                lineToRelative(-16.68f, -23.35f)
                arcToRelative(8f, 8f, 0f, false, true, 13f, -9.3f)
                lineTo(188f, 166.24f)
                lineToRelative(13.49f, -18.89f)
                arcToRelative(8f, 8f, 0f, false, true, 13f, 9.3f)
                close()
                moveTo(123.6f, 171.31f)
                curveToRelative(-4f, -1.16f, -8.14f, -2.35f, -10.45f, -3.84f)
                curveToRelative(-1.25f, -0.82f, -1.23f, -1f, -1.11f, -1.9f)
                arcToRelative(4.54f, 4.54f, 0f, false, true, 2f, -3.67f)
                curveToRelative(4.6f, -3.12f, 15.34f, -1.73f, 19.83f, -0.56f)
                arcTo(8f, 8f, 0f, false, false, 138f, 145.86f)
                curveToRelative(-2.12f, -0.55f, -21f, -5.22f, -32.84f, 2.76f)
                arcToRelative(20.58f, 20.58f, 0f, false, false, -9f, 14.94f)
                curveToRelative(-2f, 15.89f, 13.65f, 20.42f, 23f, 23.12f)
                curveToRelative(12.06f, 3.49f, 13.12f, 4.92f, 12.78f, 7.59f)
                curveToRelative(-0.31f, 2.41f, -1.26f, 3.33f, -2.14f, 3.93f)
                curveToRelative(-4.6f, 3.06f, -15.17f, 1.56f, -19.55f, 0.35f)
                arcTo(8f, 8f, 0f, true, false, 106f, 214f)
                arcToRelative(60.43f, 60.43f, 0f, false, false, 15.18f, 2f)
                curveToRelative(5.82f, 0f, 12.3f, -1f, 17.49f, -4.46f)
                arcToRelative(20.82f, 20.82f, 0f, false, false, 9.19f, -15.23f)
                curveTo(150f, 179f, 133.49f, 174.17f, 123.6f, 171.31f)
                close()
                moveTo(80f, 144f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(52f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(216f, 88f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                horizontalLineTo(56f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineToRelative(56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                close()
                moveToRelative(-27.31f, -8f)
                lineTo(160f, 51.31f)
                verticalLineTo(80f)
                close()
            }
        }.build()
        return _FileTsx!!
    }

@Suppress("ObjectPropertyName")
private var _FileTsx: ImageVector? = null
