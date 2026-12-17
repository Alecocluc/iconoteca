package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CameraRotate: ImageVector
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
                moveTo(208f, 52f)
                horizontalLineTo(182.42f)
                lineTo(170f, 33.34f)
                arcTo(12f, 12f, 0f, false, false, 160f, 28f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -10f, 5.34f)
                lineTo(73.57f, 52f)
                horizontalLineTo(48f)
                arcTo(28f, 28f, 0f, false, false, 20f, 80f)
                verticalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(208f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(80f)
                arcTo(28f, 28f, 0f, false, false, 208f, 52f)
                close()
                moveToRelative(4f, 140f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 10f, -5.34f)
                lineTo(102.42f, 52f)
                horizontalLineToRelative(51.15f)
                lineTo(166f, 70.66f)
                arcTo(12f, 12f, 0f, false, false, 176f, 76f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-32f, -92f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, -7.76f, -21.14f)
                arcToRelative(28.07f, 28.07f, 0f, false, false, -29f, 2.73f)
                arcTo(12f, 12f, 0f, false, true, 96.79f, 94.4f)
                arcToRelative(52.28f, 52.28f, 0f, false, true, 61.14f, -0.91f)
                arcTo(12f, 12f, 0f, false, true, 180f, 100f)
                close()
                moveToRelative(-18.41f, 52.8f)
                arcToRelative(12f, 12f, 0f, false, true, -2.38f, 16.8f)
                arcToRelative(51.71f, 51.71f, 0f, false, true, -31.13f, 10.34f)
                arcToRelative(52.3f, 52.3f, 0f, false, true, -30f, -9.44f)
                arcTo(12f, 12f, 0f, false, true, 76f, 164f)
                verticalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 7.76f, 21.14f)
                arcToRelative(28.07f, 28.07f, 0f, false, false, 29f, -2.73f)
                arcTo(12f, 12f, 0f, false, true, 161.59f, 152.8f)
                close()
            }
        }.build()
        return _CameraRotate!!
    }

@Suppress("ObjectPropertyName")
private var _CameraRotate: ImageVector? = null
