package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Jeep: ImageVector
    get() {
        if (_Jeep != null) {
            return _Jeep!!
        }
        _Jeep = ImageVector.Builder(
            name = "Jeep",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 103.47f)
                arcTo(8.17f, 8.17f, 0f, false, false, 239.73f, 96f)
                horizontalLineToRelative(-9.26f)
                lineToRelative(-9.29f, -43.35f)
                arcTo(16.08f, 16.08f, 0f, false, false, 205.53f, 40f)
                horizontalLineTo(50.47f)
                arcTo(16.08f, 16.08f, 0f, false, false, 34.82f, 52.65f)
                lineTo(25.53f, 96f)
                horizontalLineTo(16.27f)
                arcTo(8.17f, 8.17f, 0f, false, false, 8f, 103.47f)
                arcTo(8f, 8f, 0f, false, false, 16f, 112f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(184f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(136.27f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 7.47f, -8.25f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(136.27f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 7.47f, -8.25f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(112f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, false, 248f, 103.47f)
                close()
                moveTo(68f, 152f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 68f, 152f)
                close()
                moveToRelative(120f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 152f)
                close()
            }
        }.build()
        return _Jeep!!
    }

@Suppress("ObjectPropertyName")
private var _Jeep: ImageVector? = null
