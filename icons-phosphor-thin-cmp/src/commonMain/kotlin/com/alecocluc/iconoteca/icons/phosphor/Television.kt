package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Television: ImageVector
    get() {
        if (_Television != null) {
            return _Television!!
        }
        _Television = ImageVector.Builder(
            name = "Television",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 68f)
                horizontalLineTo(137.66f)
                lineToRelative(41.17f, -41.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(128f, 66.34f)
                lineTo(82.83f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(118.34f, 68f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 216f, 68f)
                close()
                moveTo(36f, 200f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(148f)
                verticalLineTo(204f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 200f)
                close()
                moveToRelative(184f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(156f)
                verticalLineTo(76f)
                horizontalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-24f, -84f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 196f, 116f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 196f, 164f)
                close()
            }
        }.build()
        return _Television!!
    }

@Suppress("ObjectPropertyName")
private var _Television: ImageVector? = null
