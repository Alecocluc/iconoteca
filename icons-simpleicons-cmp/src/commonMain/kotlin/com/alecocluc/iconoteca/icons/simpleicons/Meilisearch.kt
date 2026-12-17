package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Meilisearch: ImageVector
    get() {
        if (_Meilisearch != null) {
            return _Meilisearch!!
        }
        _Meilisearch = ImageVector.Builder(
            name = "Meilisearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.505f, 18.998f)
                lineToRelative(4.434f, -11.345f)
                arcToRelative(4.168f, 4.168f, 0f, false, true, 3.882f, -2.651f)
                horizontalLineToRelative(2.674f)
                lineToRelative(-4.434f, 11.345f)
                arcToRelative(4.169f, 4.169f, 0f, false, true, -3.883f, 2.651f)
                horizontalLineTo(6.505f)
                close()
                moveToRelative(6.505f, 0f)
                lineToRelative(4.434f, -11.345f)
                arcToRelative(4.169f, 4.169f, 0f, false, true, 3.883f, -2.651f)
                horizontalLineTo(24f)
                lineToRelative(-4.434f, 11.345f)
                arcToRelative(4.168f, 4.168f, 0f, false, true, -3.882f, 2.651f)
                horizontalLineTo(13.01f)
                close()
                moveToRelative(-13.01f, 0f)
                lineTo(4.434f, 7.653f)
                arcToRelative(4.168f, 4.168f, 0f, false, true, 3.882f, -2.651f)
                horizontalLineToRelative(2.674f)
                lineTo(6.556f, 16.347f)
                arcToRelative(4.169f, 4.169f, 0f, false, true, -3.883f, 2.651f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Meilisearch!!
    }

@Suppress("ObjectPropertyName")
private var _Meilisearch: ImageVector? = null
