package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Pants: ImageVector
    get() {
        if (_Pants != null) {
            return _Pants!!
        }
        _Pants = ImageVector.Builder(
            name = "Pants",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.91f, 214.51f)
                lineToRelative(-22f, -176f)
                arcTo(12f, 12f, 0f, false, false, 186f, 28f)
                horizontalLineTo(70f)
                arcTo(12f, 12f, 0f, false, false, 58.09f, 38.51f)
                lineToRelative(-22f, 176f)
                arcTo(12f, 12f, 0f, false, false, 48f, 228f)
                horizontalLineTo(88.69f)
                arcToRelative(12f, 12f, 0f, false, false, 11.64f, -9.06f)
                lineTo(128f, 112f)
                lineToRelative(27.67f, 106.94f)
                arcTo(12f, 12f, 0f, false, false, 167.31f, 228f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 11.91f, -13.49f)
                close()
                moveTo(197.52f, 99.9f)
                arcTo(36f, 36f, 0f, false, true, 164.23f, 68f)
                horizontalLineToRelative(29.3f)
                close()
                moveTo(70f, 36f)
                horizontalLineTo(186f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 3.5f)
                lineTo(192.53f, 60f)
                horizontalLineTo(63.47f)
                lineTo(66f, 39.5f)
                arcTo(4f, 4f, 0f, false, true, 70f, 36f)
                close()
                moveTo(62.47f, 68f)
                horizontalLineToRelative(29.3f)
                arcTo(36f, 36f, 0f, false, true, 58.48f, 99.9f)
                close()
                moveToRelative(30.1f, 149f)
                arcToRelative(4f, 4f, 0f, false, true, -3.88f, 3f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4.5f)
                lineTo(57.47f, 108f)
                arcTo(44.05f, 44.05f, 0f, false, false, 99.81f, 68f)
                horizontalLineTo(124f)
                verticalLineTo(95.49f)
                close()
                moveTo(211f, 218.65f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, 1.35f)
                horizontalLineTo(167.31f)
                arcToRelative(4f, 4f, 0f, false, true, -3.89f, -3.06f)
                lineTo(132f, 95.49f)
                verticalLineTo(68f)
                horizontalLineToRelative(24.19f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 42.34f, 40f)
                lineTo(212f, 215.5f)
                arcTo(4f, 4f, 0f, false, true, 211f, 218.65f)
                close()
            }
        }.build()
        return _Pants!!
    }

@Suppress("ObjectPropertyName")
private var _Pants: ImageVector? = null
