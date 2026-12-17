package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandEye: ImageVector
    get() {
        if (_HandEye != null) {
            return _HandEye!!
        }
        _HandEye = ImageVector.Builder(
            name = "HandEye",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 184f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 184f)
                close()
                moveToRelative(76f, -68f)
                verticalLineToRelative(36f)
                arcToRelative(92f, 92f, 0f, false, true, -184f, 0f)
                verticalLineTo(76f)
                arcTo(32f, 32f, 0f, false, true, 76f, 45f)
                verticalLineTo(44f)
                arcToRelative(32f, 32f, 0f, false, true, 60.79f, -14f)
                arcTo(32f, 32f, 0f, false, true, 180f, 60f)
                verticalLineTo(85f)
                arcToRelative(32f, 32f, 0f, false, true, 40f, 31f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(60f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(44f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(76f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(76f)
                arcToRelative(68f, 68f, 0f, false, false, 136f, 0f)
                close()
                moveToRelative(-68f, 12f)
                arcToRelative(55.8f, 55.8f, 0f, false, false, -49.89f, 30.54f)
                arcToRelative(12f, 12f, 0f, false, false, 21.37f, 10.92f)
                arcToRelative(32f, 32f, 0f, false, true, 57f, 0f)
                arcTo(12f, 12f, 0f, false, false, 167.21f, 176f)
                arcToRelative(11.83f, 11.83f, 0f, false, false, 5.45f, -1.32f)
                arcToRelative(12f, 12f, 0f, false, false, 5.23f, -16.14f)
                arcTo(55.8f, 55.8f, 0f, false, false, 128f, 128f)
                close()
            }
        }.build()
        return _HandEye!!
    }

@Suppress("ObjectPropertyName")
private var _HandEye: ImageVector? = null
