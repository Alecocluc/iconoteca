package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BookmarksSimple: ImageVector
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
                moveTo(160f, 58f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 72f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 9.49f, 4.88f)
                lineTo(112f, 191.37f)
                lineToRelative(52.52f, 37.51f)
                arcTo(6f, 6f, 0f, false, false, 174f, 224f)
                verticalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 160f, 58f)
                close()
                moveToRelative(2f, 154.34f)
                lineToRelative(-46.52f, -33.22f)
                arcToRelative(6f, 6f, 0f, false, false, -7f, 0f)
                lineTo(62f, 212.34f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(206f, 40f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(192f)
                arcTo(14f, 14f, 0f, false, true, 206f, 40f)
                close()
            }
        }.build()
        return _BookmarksSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarksSimple: ImageVector? = null
