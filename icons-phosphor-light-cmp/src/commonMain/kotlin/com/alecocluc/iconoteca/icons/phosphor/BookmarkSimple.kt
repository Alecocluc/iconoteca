package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BookmarkSimple: ImageVector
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
                moveTo(184f, 34f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 48f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 9.18f, 5.09f)
                lineToRelative(60.81f, -38f)
                lineToRelative(60.83f, 38f)
                arcTo(6f, 6f, 0f, false, false, 198f, 224f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 184f, 34f)
                close()
                moveToRelative(2f, 179.17f)
                lineToRelative(-54.83f, -34.26f)
                arcToRelative(6f, 6f, 0f, false, false, -6.36f, 0f)
                lineTo(70f, 213.17f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _BookmarkSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkSimple: ImageVector? = null
