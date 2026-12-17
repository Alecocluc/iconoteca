package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.EmojiPeople: ImageVector
    get() {
        if (_EmojiPeople != null) {
            return _EmojiPeople!!
        }
        _EmojiPeople = ImageVector.Builder(
            name = "EmojiPeople",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.89f, 8.11f)
                curveTo(15.5f, 7.72f, 14.83f, 7f, 13.53f, 7f)
                horizontalLineToRelative(-2.54f)
                curveTo(8.24f, 6.99f, 6f, 4.75f, 6f, 2f)
                horizontalLineTo(4f)
                curveToRelative(0f, 3.16f, 2.11f, 5.84f, 5f, 6.71f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(10.05f)
                lineTo(18.95f, 14f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-4.47f, -4.48f)
                close()
            }
        }.build()
        return _EmojiPeople!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiPeople: ImageVector? = null
