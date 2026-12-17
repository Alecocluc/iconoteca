package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bookmark: ImageVector
    get() {
        if (_Bookmark != null) {
            return _Bookmark!!
        }
        _Bookmark = ImageVector.Builder(
            name = "Bookmark",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 28f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 48f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 18.36f, 10.18f)
                lineToRelative(57.63f, -36f)
                lineToRelative(57.65f, 36f)
                arcTo(12f, 12f, 0f, false, false, 204f, 224f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 184f, 28f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineTo(154.35f)
                lineToRelative(-45.65f, -28.53f)
                arcToRelative(12f, 12f, 0f, false, false, -12.72f, 0f)
                lineTo(76f, 154.35f)
                verticalLineTo(52f)
                close()
                moveTo(134.35f, 173.82f)
                arcToRelative(12f, 12f, 0f, false, false, -12.72f, 0f)
                lineTo(76f, 202.35f)
                verticalLineToRelative(-19.7f)
                lineToRelative(52f, -32.5f)
                lineToRelative(52f, 32.5f)
                verticalLineToRelative(19.7f)
                close()
            }
        }.build()
        return _Bookmark!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark: ImageVector? = null
