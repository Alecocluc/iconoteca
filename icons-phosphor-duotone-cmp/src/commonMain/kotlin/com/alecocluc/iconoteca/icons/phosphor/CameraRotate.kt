package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CameraRotate: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 80f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 48f, 64f)
                horizontalLineTo(80f)
                lineTo(96f, 40f)
                horizontalLineToRelative(64f)
                lineToRelative(16f, 24f)
                horizontalLineToRelative(32f)
                arcTo(16f, 16f, 0f, false, true, 224f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 56f)
                horizontalLineTo(180.28f)
                lineTo(166.65f, 35.56f)
                arcTo(8f, 8f, 0f, false, false, 160f, 32f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -6.65f, 3.56f)
                lineTo(75.71f, 56f)
                horizontalLineTo(48f)
                arcTo(24f, 24f, 0f, false, false, 24f, 80f)
                verticalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(208f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 208f, 56f)
                close()
                moveToRelative(8f, 136f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 6.66f, -3.56f)
                lineTo(100.28f, 48f)
                horizontalLineToRelative(55.43f)
                lineToRelative(13.63f, 20.44f)
                arcTo(8f, 8f, 0f, false, false, 176f, 72f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveTo(176f, 96f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(5.15f)
                arcToRelative(32.12f, 32.12f, 0f, false, false, -40.34f, -1.61f)
                arcTo(8f, 8f, 0f, false, true, 99.19f, 97.6f)
                arcTo(48.21f, 48.21f, 0f, false, true, 160f, 100.23f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-17.61f, 59.2f)
                arcToRelative(8f, 8f, 0f, false, true, -1.58f, 11.2f)
                arcTo(48.21f, 48.21f, 0f, false, true, 96f, 163.77f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-5.15f)
                arcToRelative(32.12f, 32.12f, 0f, false, false, 40.34f, 1.61f)
                arcTo(8f, 8f, 0f, false, true, 158.39f, 155.2f)
                close()
            }
        }.build()
        return _CameraRotate!!
    }

@Suppress("ObjectPropertyName")
private var _CameraRotate: ImageVector? = null
