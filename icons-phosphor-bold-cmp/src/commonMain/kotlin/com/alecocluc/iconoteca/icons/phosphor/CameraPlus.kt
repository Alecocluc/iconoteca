package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CameraPlus: ImageVector
    get() {
        if (_CameraPlus != null) {
            return _CameraPlus!!
        }
        _CameraPlus = ImageVector.Builder(
            name = "CameraPlus",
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
                moveToRelative(-40f, -56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(140f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(148f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(20f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                arcTo(12f, 12f, 0f, false, true, 172f, 136f)
                close()
            }
        }.build()
        return _CameraPlus!!
    }

@Suppress("ObjectPropertyName")
private var _CameraPlus: ImageVector? = null
