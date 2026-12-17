package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CameraRotate: ImageVector
    get() {
        if (_CameraRotate != null) {
            return _CameraRotate!!
        }
        _CameraRotate = ImageVector.Builder(
            name = "CameraRotate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 58f)
                horizontalLineTo(179.21f)
                lineTo(165f, 36.67f)
                arcTo(6f, 6f, 0f, false, false, 160f, 34f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -5f, 2.67f)
                lineTo(76.78f, 58f)
                horizontalLineTo(48f)
                arcTo(22f, 22f, 0f, false, false, 26f, 80f)
                verticalLineTo(192f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(208f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(80f)
                arcTo(22f, 22f, 0f, false, false, 208f, 58f)
                close()
                moveToRelative(10f, 134f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(48f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(80f)
                arcTo(10f, 10f, 0f, false, true, 48f, 70f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 5f, -2.67f)
                lineTo(99.21f, 46f)
                horizontalLineToRelative(57.57f)
                lineTo(171f, 67.33f)
                arcTo(6f, 6f, 0f, false, false, 176f, 70f)
                horizontalLineToRelative(32f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                close()
                moveTo(174f, 96f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(10f)
                lineToRelative(-2f, -2.09f)
                arcToRelative(34.12f, 34.12f, 0f, false, false, -44.38f, -3.12f)
                arcToRelative(6f, 6f, 0f, true, true, -7.22f, -9.59f)
                arcToRelative(46.2f, 46.2f, 0f, false, true, 60.14f, 4.27f)
                arcToRelative(0.47f, 0.47f, 0f, false, false, 0.1f, 0.1f)
                lineTo(162f, 105f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-17.2f, 60.4f)
                arcToRelative(6f, 6f, 0f, false, true, -1.19f, 8.4f)
                arcToRelative(46.18f, 46.18f, 0f, false, true, -60.14f, -4.27f)
                lineToRelative(-0.1f, -0.1f)
                lineTo(94f, 159f)
                verticalLineToRelative(9f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(102f)
                lineToRelative(2f, 2.09f)
                arcToRelative(34.12f, 34.12f, 0f, false, false, 44.38f, 3.12f)
                arcTo(6f, 6f, 0f, false, true, 156.8f, 156.4f)
                close()
            }
        }.build()
        return _CameraRotate!!
    }

@Suppress("ObjectPropertyName")
private var _CameraRotate: ImageVector? = null
