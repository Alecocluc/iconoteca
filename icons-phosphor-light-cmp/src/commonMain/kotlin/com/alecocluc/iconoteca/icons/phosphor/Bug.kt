package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bug: ImageVector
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
                moveTo(146f, 92f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 146f, 92f)
                close()
                moveTo(100f, 82f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 100f, 82f)
                close()
                moveToRelative(146f, 46f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(214f)
                verticalLineToRelative(10f)
                arcToRelative(85.88f, 85.88f, 0f, false, true, -3.45f, 24.08f)
                lineTo(234.4f, 178.5f)
                arcToRelative(6f, 6f, 0f, false, true, -4.8f, 11f)
                lineToRelative(-23.23f, -10.15f)
                arcToRelative(86f, 86f, 0f, false, true, -156.74f, 0f)
                lineTo(26.4f, 189.5f)
                arcToRelative(6f, 6f, 0f, true, true, -4.8f, -11f)
                lineToRelative(23.85f, -10.42f)
                arcTo(85.88f, 85.88f, 0f, false, true, 42f, 144f)
                verticalLineTo(134f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(42f)
                verticalLineTo(112f)
                arcToRelative(85.88f, 85.88f, 0f, false, true, 3.45f, -24.08f)
                lineTo(21.6f, 77.5f)
                arcToRelative(6f, 6f, 0f, false, true, 4.8f, -11f)
                lineTo(49.63f, 76.65f)
                arcToRelative(86f, 86f, 0f, false, true, 156.74f, 0f)
                lineTo(229.6f, 66.5f)
                arcToRelative(6f, 6f, 0f, true, true, 4.8f, 11f)
                lineTo(210.55f, 87.92f)
                arcTo(85.88f, 85.88f, 0f, false, true, 214f, 112f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(26f)
                arcTo(6f, 6f, 0f, false, true, 246f, 128f)
                close()
                moveTo(54f, 122f)
                horizontalLineTo(202f)
                verticalLineTo(112f)
                arcToRelative(74f, 74f, 0f, false, false, -148f, 0f)
                close()
                moveToRelative(68f, 95.74f)
                verticalLineTo(134f)
                horizontalLineTo(54f)
                verticalLineToRelative(10f)
                arcTo(74.09f, 74.09f, 0f, false, false, 122f, 217.74f)
                close()
                moveTo(202f, 134f)
                horizontalLineTo(134f)
                verticalLineToRelative(83.74f)
                arcTo(74.09f, 74.09f, 0f, false, false, 202f, 144f)
                close()
            }
        }.build()
        return _Bug!!
    }

@Suppress("ObjectPropertyName")
private var _Bug: ImageVector? = null
