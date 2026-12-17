package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileCode: ImageVector
    get() {
        if (_FileCode != null) {
            return _FileCode!!
        }
        _FileCode = ImageVector.Builder(
            name = "FileCode",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178.83f, 149.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(170.34f, 152f)
                lineToRelative(-21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, -5.66f)
                close()
                moveToRelative(-72f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(24f, 24f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineTo(85.66f, 152f)
                lineToRelative(21.17f, -21.17f)
                arcTo(4f, 4f, 0f, false, false, 106.83f, 125.17f)
                close()
                moveTo(212f, 88f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 56f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineToRelative(56f, 56f)
                arcTo(4f, 4f, 0f, false, true, 212f, 88f)
                close()
                moveToRelative(-56f, -4f)
                horizontalLineToRelative(42.34f)
                lineTo(156f, 41.65f)
                close()
                moveToRelative(48f, 132f)
                verticalLineTo(92f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(36f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, false, 204f, 216f)
                close()
            }
        }.build()
        return _FileCode!!
    }

@Suppress("ObjectPropertyName")
private var _FileCode: ImageVector? = null
