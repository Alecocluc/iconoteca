package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EmojiObjects: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 18f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                curveToRelative(-0.46f, 0f, -0.93f, 0.04f, -1.4f, 0.14f)
                curveToRelative(-2.76f, 0.53f, -4.96f, 2.76f, -5.48f, 5.52f)
                curveToRelative(-0.48f, 2.61f, 0.48f, 5.01f, 2.22f, 6.56f)
                curveToRelative(0.43f, 0.38f, 0.66f, 0.91f, 0.66f, 1.47f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(0.28f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, 3.44f, 0f)
                horizontalLineTo(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-2.31f)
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
                moveToRelative(1.31f, -3.26f)
                curveToRelative(-0.09f, 0.08f, -0.16f, 0.18f, -0.24f, 0.26f)
                horizontalLineTo(8.92f)
                curveToRelative(-0.08f, -0.09f, -0.15f, -0.19f, -0.24f, -0.27f)
                curveToRelative(-1.32f, -1.18f, -1.91f, -2.94f, -1.59f, -4.7f)
                curveToRelative(0.36f, -1.94f, 1.96f, -3.55f, 3.89f, -3.93f)
                curveToRelative(0.34f, -0.07f, 0.68f, -0.1f, 1.02f, -0.1f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                curveToRelative(0f, 1.43f, -0.61f, 2.79f, -1.69f, 3.74f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 11f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.672f, 9.58f)
                lineToRelative(0.707f, -0.706f)
                lineToRelative(2.122f, 2.121f)
                lineToRelative(-0.707f, 0.707f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.208f, 11.712f)
                lineToRelative(-0.707f, -0.707f)
                lineToRelative(2.121f, -2.121f)
                lineToRelative(0.707f, 0.707f)
                close()
            }
        }.build()
        return _EmojiObjects!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiObjects: ImageVector? = null
