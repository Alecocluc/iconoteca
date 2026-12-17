package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.What3words: ImageVector
    get() {
        if (_What3words != null) {
            return _What3words!!
        }
        _What3words = ImageVector.Builder(
            name = "What3words",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(13.515f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.696f, 0.987f)
                lineToRelative(-3f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.711f, 0.513f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.712f, -0.987f)
                lineToRelative(3f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.727f, -0.513f)
                close()
                moveToRelative(-4.499f, 0.002f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.695f, 0.985f)
                lineToRelative(-3f, 9f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 17.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.712f, -0.987f)
                lineToRelative(3f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.728f, -0.511f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.695f, 0.985f)
                lineToRelative(-3f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.711f, 0.513f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.712f, -0.987f)
                lineToRelative(3f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.728f, -0.511f)
                close()
            }
        }.build()
        return _What3words!!
    }

@Suppress("ObjectPropertyName")
private var _What3words: ImageVector? = null
