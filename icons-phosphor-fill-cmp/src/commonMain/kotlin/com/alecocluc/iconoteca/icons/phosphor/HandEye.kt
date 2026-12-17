package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HandEye: ImageVector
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
                moveTo(188f, 88f)
                arcToRelative(27.75f, 27.75f, 0f, false, false, -12f, 2.71f)
                verticalLineTo(60f)
                arcToRelative(28f, 28f, 0f, false, false, -41.36f, -24.6f)
                arcTo(28f, 28f, 0f, false, false, 80f, 44f)
                verticalLineToRelative(6.71f)
                arcTo(27.75f, 27.75f, 0f, false, false, 68f, 48f)
                arcTo(28f, 28f, 0f, false, false, 40f, 76f)
                verticalLineToRelative(76f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                verticalLineTo(116f)
                arcTo(28f, 28f, 0f, false, false, 188f, 88f)
                close()
                moveToRelative(12f, 64f)
                arcToRelative(72f, 72f, 0f, false, true, -144f, 0f)
                verticalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(36f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(44f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(60f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(60f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(60f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(-72f, -24f)
                curveToRelative(-36.52f, 0f, -54.41f, 34.94f, -55.16f, 36.42f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 7.16f)
                curveTo(73.59f, 173.06f, 91.48f, 208f, 128f, 208f)
                reflectiveCurveToRelative(54.41f, -34.94f, 55.16f, -36.42f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -7.16f)
                curveTo(182.41f, 162.94f, 164.52f, 128f, 128f, 128f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 184f)
                close()
            }
        }.build()
        return _HandEye!!
    }

@Suppress("ObjectPropertyName")
private var _HandEye: ImageVector? = null
