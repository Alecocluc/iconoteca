package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bug: ImageVector
    get() {
        if (_Bug != null) {
            return _Bug!!
        }
        _Bug = ImageVector.Builder(
            name = "Bug",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 128f)
                verticalLineToRelative(16f)
                arcToRelative(80f, 80f, 0f, false, true, -160f, 0f)
                verticalLineTo(128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 92f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 144f, 92f)
                close()
                moveTo(100f, 80f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 100f, 80f)
                close()
                moveToRelative(116f, 64f)
                arcTo(87.76f, 87.76f, 0f, false, true, 213f, 167f)
                lineToRelative(22.24f, 9.72f)
                arcTo(8f, 8f, 0f, false, true, 232f, 192f)
                arcToRelative(7.89f, 7.89f, 0f, false, true, -3.2f, -0.67f)
                lineTo(207.38f, 182f)
                arcToRelative(88f, 88f, 0f, false, true, -158.76f, 0f)
                lineTo(27.2f, 191.33f)
                arcTo(7.89f, 7.89f, 0f, false, true, 24f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -3.2f, -15.33f)
                lineTo(43f, 167f)
                arcTo(87.76f, 87.76f, 0f, false, true, 40f, 144f)
                verticalLineToRelative(-8f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineToRelative(-8f)
                arcToRelative(87.76f, 87.76f, 0f, false, true, 3f, -23f)
                lineTo(20.8f, 79.33f)
                arcToRelative(8f, 8f, 0f, true, true, 6.4f, -14.66f)
                lineTo(48.62f, 74f)
                arcToRelative(88f, 88f, 0f, false, true, 158.76f, 0f)
                lineToRelative(21.42f, -9.36f)
                arcToRelative(8f, 8f, 0f, false, true, 6.4f, 14.66f)
                lineTo(213f, 89.05f)
                arcToRelative(87.76f, 87.76f, 0f, false, true, 3f, 23f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(216f)
                close()
                moveTo(56f, 120f)
                horizontalLineTo(200f)
                verticalLineToRelative(-8f)
                arcToRelative(72f, 72f, 0f, false, false, -144f, 0f)
                close()
                moveToRelative(64f, 95.54f)
                verticalLineTo(136f)
                horizontalLineTo(56f)
                verticalLineToRelative(8f)
                arcTo(72.08f, 72.08f, 0f, false, false, 120f, 215.54f)
                close()
                moveTo(200f, 144f)
                verticalLineToRelative(-8f)
                horizontalLineTo(136f)
                verticalLineToRelative(79.54f)
                arcTo(72.08f, 72.08f, 0f, false, false, 200f, 144f)
                close()
            }
        }.build()
        return _Bug!!
    }

@Suppress("ObjectPropertyName")
private var _Bug: ImageVector? = null
