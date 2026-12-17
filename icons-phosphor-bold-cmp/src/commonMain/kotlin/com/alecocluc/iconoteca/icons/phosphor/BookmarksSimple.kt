package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BookmarksSimple: ImageVector
    get() {
        if (_BookmarksSimple != null) {
            return _BookmarksSimple!!
        }
        _BookmarksSimple = ImageVector.Builder(
            name = "BookmarksSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 56f)
                horizontalLineTo(60f)
                arcTo(20f, 20f, 0f, false, false, 40f, 76f)
                verticalLineTo(228f)
                arcToRelative(12f, 12f, 0f, false, false, 19f, 9.76f)
                lineToRelative(49f, -35f)
                lineToRelative(49f, 35f)
                arcTo(12f, 12f, 0f, false, false, 176f, 228f)
                verticalLineTo(76f)
                arcTo(20f, 20f, 0f, false, false, 156f, 56f)
                close()
                moveToRelative(-4f, 148.68f)
                lineToRelative(-37f, -26.45f)
                arcToRelative(12f, 12f, 0f, false, false, -14f, 0f)
                lineTo(64f, 204.68f)
                verticalLineTo(80f)
                horizontalLineToRelative(88f)
                close()
                moveTo(216f, 36f)
                verticalLineTo(188f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(40f)
                horizontalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(196f)
                arcTo(20f, 20f, 0f, false, true, 216f, 36f)
                close()
            }
        }.build()
        return _BookmarksSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarksSimple: ImageVector? = null
