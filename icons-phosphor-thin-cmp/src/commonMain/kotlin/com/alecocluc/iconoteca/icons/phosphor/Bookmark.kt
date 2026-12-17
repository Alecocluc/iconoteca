package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bookmark: ImageVector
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
                moveTo(184f, 36f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 48f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 6.12f, 3.39f)
                lineTo(128f, 188.72f)
                lineToRelative(61.89f, 38.67f)
                arcTo(4f, 4f, 0f, false, false, 192f, 228f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, 1.94f, -0.5f)
                arcTo(4f, 4f, 0f, false, false, 196f, 224f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 184f, 36f)
                close()
                moveTo(72f, 44f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(168.78f)
                lineToRelative(-57.89f, -36.17f)
                arcToRelative(4f, 4f, 0f, false, false, -4.24f, 0f)
                lineTo(68f, 168.78f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 72f, 44f)
                close()
                moveToRelative(58.11f, 136.61f)
                arcToRelative(4f, 4f, 0f, false, false, -4.24f, 0f)
                lineTo(68f, 216.78f)
                verticalLineTo(178.22f)
                lineToRelative(60f, -37.5f)
                lineToRelative(60f, 37.5f)
                verticalLineToRelative(38.56f)
                close()
            }
        }.build()
        return _Bookmark!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark: ImageVector? = null
