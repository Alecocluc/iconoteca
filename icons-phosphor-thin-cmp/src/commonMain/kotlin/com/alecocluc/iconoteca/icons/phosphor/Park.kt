package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Park: ImageVector
    get() {
        if (_Park != null) {
            return _Park!!
        }
        _Park = ImageVector.Builder(
            name = "Park",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 196f)
                horizontalLineTo(196f)
                verticalLineTo(164f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 3.88f, -5f)
                lineToRelative(-32f, -128f)
                arcToRelative(4f, 4f, 0f, false, false, -7.76f, 0f)
                lineToRelative(-32f, 128f)
                arcToRelative(4f, 4f, 0f, false, false, 3.88f, 5f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(32f)
                horizontalLineTo(116f)
                verticalLineTo(172f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(116f)
                verticalLineTo(140f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(52f)
                verticalLineToRelative(24f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(52f)
                verticalLineToRelative(24f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(192f, 48.49f)
                lineTo(218.88f, 156f)
                horizontalLineTo(165.12f)
                close()
                moveTo(60f, 140f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(24f)
                horizontalLineTo(60f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(24f)
                horizontalLineTo(60f)
                close()
                moveToRelative(56f, -80f)
                arcTo(24f, 24f, 0f, true, false, 92f, 68f)
                arcTo(24f, 24f, 0f, false, false, 116f, 92f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 116f, 52f)
                close()
            }
        }.build()
        return _Park!!
    }

@Suppress("ObjectPropertyName")
private var _Park: ImageVector? = null
