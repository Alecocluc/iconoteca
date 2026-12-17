package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bookmark: ImageVector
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
                moveTo(72f, 46f)
                horizontalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(165.18f)
                lineToRelative(-54.83f, -34.27f)
                arcToRelative(6f, 6f, 0f, false, false, -6.36f, 0f)
                lineTo(70f, 165.17f)
                verticalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 72f, 46f)
                close()
                moveToRelative(59.17f, 132.91f)
                arcToRelative(6f, 6f, 0f, false, false, -6.36f, 0f)
                lineTo(70f, 213.17f)
                verticalLineTo(179.33f)
                lineToRelative(58f, -36.25f)
                lineToRelative(58f, 36.25f)
                verticalLineToRelative(33.84f)
                close()
            }
        }.build()
        return _Bookmark!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark: ImageVector? = null
