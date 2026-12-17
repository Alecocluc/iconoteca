package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Moped: ImageVector
    get() {
        if (_Moped != null) {
            return _Moped!!
        }
        _Moped = ImageVector.Builder(
            name = "Moped",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(131f, 168f)
                horizontalLineTo(8f)
                arcToRelative(48f, 48f, 0f, false, true, 32f, -45.27f)
                verticalLineTo(96f)
                horizontalLineToRelative(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 128f)
                arcToRelative(39.3f, 39.3f, 0f, false, false, -6.27f, 0.5f)
                lineTo(175.49f, 37.19f)
                arcTo(8f, 8f, 0f, false, false, 168f, 32f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(26.46f)
                lineToRelative(32.3f, 86.13f)
                arcToRelative(40.13f, 40.13f, 0f, false, false, -18f, 25.87f)
                horizontalLineTo(136.54f)
                lineToRelative(-25f, -66.81f)
                arcTo(8f, 8f, 0f, false, false, 104f, 88f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(13.39f)
                arcTo(56.12f, 56.12f, 0f, false, false, 0f, 168f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8.8f)
                arcToRelative(40f, 40f, 0f, false, false, 78.4f, 0f)
                horizontalLineToRelative(81.6f)
                arcTo(40f, 40f, 0f, true, false, 216f, 128f)
                close()
                moveTo(56f, 192f)
                arcToRelative(24f, 24f, 0f, false, true, -22.62f, -16f)
                horizontalLineTo(78.62f)
                arcTo(24f, 24f, 0f, false, true, 56f, 192f)
                close()
                moveTo(16.81f, 160f)
                arcToRelative(40.07f, 40.07f, 0f, false, true, 25.86f, -29.73f)
                arcTo(8f, 8f, 0f, false, false, 48f, 122.73f)
                verticalLineTo(104f)
                horizontalLineTo(98.46f)
                lineToRelative(21f, 56f)
                close()
                moveTo(216f, 192f)
                arcToRelative(24f, 24f, 0f, false, true, -15.43f, -42.36f)
                lineToRelative(7.94f, 21.17f)
                arcToRelative(8f, 8f, 0f, false, false, 15f, -5.62f)
                lineTo(215.55f, 144f)
                horizontalLineTo(216f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                close()
            }
        }.build()
        return _Moped!!
    }

@Suppress("ObjectPropertyName")
private var _Moped: ImageVector? = null
