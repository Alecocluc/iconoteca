package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bookmark: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 176f)
                verticalLineToRelative(48f)
                lineToRelative(-64f, -40f)
                lineTo(64f, 224f)
                verticalLineTo(176f)
                lineToRelative(64f, -40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 32f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 48f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 12.24f, 6.78f)
                lineTo(128f, 193.43f)
                lineToRelative(59.77f, 37.35f)
                arcTo(8f, 8f, 0f, false, false, 200f, 224f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 184f, 32f)
                close()
                moveToRelative(0f, 16f)
                verticalLineTo(161.57f)
                lineToRelative(-51.77f, -32.35f)
                arcToRelative(8f, 8f, 0f, false, false, -8.48f, 0f)
                lineTo(72f, 161.56f)
                verticalLineTo(48f)
                close()
                moveTo(132.23f, 177.22f)
                arcToRelative(8f, 8f, 0f, false, false, -8.48f, 0f)
                lineTo(72f, 209.57f)
                verticalLineTo(180.43f)
                lineToRelative(56f, -35f)
                lineToRelative(56f, 35f)
                verticalLineToRelative(29.14f)
                close()
            }
        }.build()
        return _Bookmark!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark: ImageVector? = null
