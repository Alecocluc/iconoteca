package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.EmojiPeople: ImageVector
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
                arcToRelative(5.023f, 5.023f, 0f, false, true, -4.92f, -4.15f)
                arcToRelative(0.998f, 0.998f, 0f, false, false, -0.98f, -0.85f)
                curveToRelative(-0.61f, 0f, -1.09f, 0.54f, -1f, 1.14f)
                arcTo(7.037f, 7.037f, 0f, false, false, 9f, 8.71f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(10.05f)
                lineToRelative(3.24f, 3.24f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-3.76f, -3.77f)
                close()
            }
        }.build()
        return _EmojiPeople!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiPeople: ImageVector? = null
