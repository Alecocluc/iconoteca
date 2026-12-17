package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bug: ImageVector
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
            ) {
                moveTo(140f, 88f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 140f, 88f)
                close()
                moveTo(100f, 72f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 100f, 72f)
                close()
                moveToRelative(120f, 72f)
                arcToRelative(91.84f, 91.84f, 0f, false, true, -2.34f, 20.64f)
                lineTo(236.81f, 173f)
                arcToRelative(12f, 12f, 0f, false, true, -9.62f, 22f)
                lineToRelative(-18f, -7.85f)
                arcToRelative(92f, 92f, 0f, false, true, -162.46f, 0f)
                lineToRelative(-18f, 7.85f)
                arcToRelative(12f, 12f, 0f, true, true, -9.62f, -22f)
                lineToRelative(19.15f, -8.36f)
                arcTo(91.84f, 91.84f, 0f, false, true, 36f, 144f)
                verticalLineToRelative(-4f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(36f)
                verticalLineToRelative(-4f)
                arcToRelative(91.84f, 91.84f, 0f, false, true, 2.34f, -20.64f)
                lineTo(19.19f, 83f)
                arcToRelative(12f, 12f, 0f, false, true, 9.62f, -22f)
                lineToRelative(18f, 7.85f)
                arcToRelative(92f, 92f, 0f, false, true, 162.46f, 0f)
                lineToRelative(18f, -7.85f)
                arcToRelative(12f, 12f, 0f, true, true, 9.62f, 22f)
                lineToRelative(-19.15f, 8.36f)
                arcTo(91.84f, 91.84f, 0f, false, true, 220f, 112f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(220f)
                close()
                moveTo(60f, 116f)
                horizontalLineTo(196f)
                verticalLineToRelative(-4f)
                arcToRelative(68f, 68f, 0f, false, false, -136f, 0f)
                close()
                moveToRelative(56f, 94.92f)
                verticalLineTo(140f)
                horizontalLineTo(60f)
                verticalLineToRelative(4f)
                arcTo(68.1f, 68.1f, 0f, false, false, 116f, 210.92f)
                close()
                moveTo(196f, 144f)
                verticalLineToRelative(-4f)
                horizontalLineTo(140f)
                verticalLineToRelative(70.92f)
                arcTo(68.1f, 68.1f, 0f, false, false, 196f, 144f)
                close()
            }
        }.build()
        return _Bug!!
    }

@Suppress("ObjectPropertyName")
private var _Bug: ImageVector? = null
