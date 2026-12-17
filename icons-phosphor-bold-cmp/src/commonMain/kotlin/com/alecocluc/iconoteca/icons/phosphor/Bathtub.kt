package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bathtub: ImageVector
    get() {
        if (_Bathtub != null) {
            return _Bathtub!!
        }
        _Bathtub = ImageVector.Builder(
            name = "Bathtub",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 92f)
                horizontalLineTo(211.3f)
                arcTo(12f, 12f, 0f, false, false, 200f, 84f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, false, -11.3f, 8f)
                horizontalLineTo(68f)
                verticalLineTo(52f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 8.24f, 6.39f)
                arcToRelative(12f, 12f, 0f, false, false, 23.52f, -4.78f)
                arcTo(32.22f, 32.22f, 0f, false, false, 44f, 52f)
                verticalLineTo(92f)
                horizontalLineTo(24f)
                arcTo(20f, 20f, 0f, false, false, 4f, 112f)
                verticalLineToRelative(32f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 56f, 59.85f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(204f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(203.85f)
                arcTo(60.07f, 60.07f, 0f, false, false, 252f, 144f)
                verticalLineTo(112f)
                arcTo(20f, 20f, 0f, false, false, 232f, 92f)
                close()
                moveToRelative(-84f, 16f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                horizontalLineTo(148f)
                close()
                moveToRelative(80f, 36f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                horizontalLineTo(64f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                verticalLineTo(116f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(116f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _Bathtub!!
    }

@Suppress("ObjectPropertyName")
private var _Bathtub: ImageVector? = null
