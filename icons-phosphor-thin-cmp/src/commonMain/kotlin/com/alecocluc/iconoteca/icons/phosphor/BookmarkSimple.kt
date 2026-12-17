package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BookmarkSimple: ImageVector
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
                moveToRelative(4f, 180.78f)
                lineToRelative(-57.89f, -36.17f)
                arcToRelative(4f, 4f, 0f, false, false, -4.24f, 0f)
                lineTo(68f, 216.78f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _BookmarkSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkSimple: ImageVector? = null
