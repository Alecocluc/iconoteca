package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BookmarkSimple: ImageVector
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
                moveToRelative(-4f, 174.35f)
                lineToRelative(-45.65f, -28.53f)
                arcToRelative(12f, 12f, 0f, false, false, -12.72f, 0f)
                lineTo(76f, 202.35f)
                verticalLineTo(52f)
                horizontalLineTo(180f)
                close()
            }
        }.build()
        return _BookmarkSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkSimple: ImageVector? = null
