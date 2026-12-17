package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bookmarks: ImageVector
    get() {
        if (_Bookmarks != null) {
            return _Bookmarks!!
        }
        _Bookmarks = ImageVector.Builder(
            name = "Bookmarks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 26f)
                horizontalLineTo(96f)
                arcTo(14f, 14f, 0f, false, false, 82f, 40f)
                verticalLineTo(58f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 72f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 9.49f, 4.88f)
                lineTo(112f, 191.37f)
                lineToRelative(52.52f, 37.51f)
                arcTo(6f, 6f, 0f, false, false, 174f, 224f)
                verticalLineTo(180.8f)
                lineToRelative(22.51f, 16.08f)
                arcTo(6f, 6f, 0f, false, false, 206f, 192f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 192f, 26f)
                close()
                moveTo(162f, 212.34f)
                lineToRelative(-46.52f, -33.22f)
                arcToRelative(6f, 6f, 0f, false, false, -7f, 0f)
                lineTo(62f, 212.34f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(32f, -32f)
                lineToRelative(-20f, -14.28f)
                verticalLineTo(72f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(94f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Bookmarks!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmarks: ImageVector? = null
