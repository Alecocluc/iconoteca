package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Spinner: ImageVector
    get() {
        if (_Spinner != null) {
            return _Spinner!!
        }
        _Spinner = ImageVector.Builder(
            name = "Spinner",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 32f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(37.25f, 58.75f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.35f)
                lineToRelative(22.63f, -22.62f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(167.6f, 77.09f)
                arcToRelative(8f, 8f, 0f, false, false, 5.65f, 13.66f)
                close()
                moveTo(224f, 120f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-45.09f, 47.6f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, 11.31f)
                lineToRelative(22.62f, 22.63f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(128f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(192f)
                arcTo(8f, 8f, 0f, false, false, 128f, 184f)
                close()
                moveTo(77.09f, 167.6f)
                lineTo(54.46f, 190.22f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(88.4f, 178.91f)
                arcTo(8f, 8f, 0f, false, false, 77.09f, 167.6f)
                close()
                moveTo(72f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 72f, 128f)
                close()
                moveTo(65.78f, 54.46f)
                arcTo(8f, 8f, 0f, false, false, 54.46f, 65.78f)
                lineTo(77.09f, 88.4f)
                arcTo(8f, 8f, 0f, false, false, 88.4f, 77.09f)
                close()
            }
        }.build()
        return _Spinner!!
    }

@Suppress("ObjectPropertyName")
private var _Spinner: ImageVector? = null
