package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.EmojiObjects: ImageVector
    get() {
        if (_EmojiObjects != null) {
            return _EmojiObjects!!
        }
        _EmojiObjects = ImageVector.Builder(
            name = "EmojiObjects",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                curveToRelative(-0.42f, 0f, -0.85f, 0.04f, -1.28f, 0.11f)
                curveToRelative(-2.81f, 0.5f, -5.08f, 2.75f, -5.6f, 5.55f)
                curveToRelative(-0.48f, 2.61f, 0.48f, 5.01f, 2.22f, 6.56f)
                curveToRelative(0.43f, 0.38f, 0.66f, 0.91f, 0.66f, 1.47f)
                verticalLineTo(21f)
                horizontalLineToRelative(2.28f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, 3.44f, 0f)
                horizontalLineTo(16f)
                verticalLineToRelative(-4.31f)
                curveToRelative(0f, -0.55f, 0.22f, -1.09f, 0.64f, -1.46f)
                arcTo(6.956f, 6.956f, 0f, false, false, 19f, 10f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                close()
                moveToRelative(2f, 16f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-1.5f, -5.59f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2.59f)
                lineTo(9.67f, 9.59f)
                lineToRelative(0.71f, -0.71f)
                lineTo(12f, 10.5f)
                lineToRelative(1.62f, -1.62f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(-1.83f, 1.82f)
                close()
            }
        }.build()
        return _EmojiObjects!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiObjects: ImageVector? = null
