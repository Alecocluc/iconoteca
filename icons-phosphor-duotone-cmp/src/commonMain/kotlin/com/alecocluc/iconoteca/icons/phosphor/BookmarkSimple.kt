package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BookmarkSimple: ImageVector
    get() {
        if (_BookmarkSimple != null) {
            return _BookmarkSimple!!
        }
        _BookmarkSimple = ImageVector.Builder(
            name = "BookmarkSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 48f)
                verticalLineTo(224f)
                lineToRelative(-64f, -40f)
                lineTo(64f, 224f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(184f)
                arcTo(8f, 8f, 0f, false, true, 192f, 48f)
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
                moveToRelative(0f, 177.57f)
                lineToRelative(-51.77f, -32.35f)
                arcToRelative(8f, 8f, 0f, false, false, -8.48f, 0f)
                lineTo(72f, 209.57f)
                verticalLineTo(48f)
                horizontalLineTo(184f)
                close()
            }
        }.build()
        return _BookmarkSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkSimple: ImageVector? = null
