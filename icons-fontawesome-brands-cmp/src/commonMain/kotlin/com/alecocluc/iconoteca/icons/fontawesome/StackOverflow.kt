package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.StackOverflow: ImageVector
    get() {
        if (_StackOverflow != null) {
            return _StackOverflow!!
        }
        _StackOverflow = ImageVector.Builder(
            name = "StackOverflow",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(291f, 311f)
                lineToRelative(-195.7f, -41.3f)
                lineToRelative(-8.2f, 39.3f)
                lineToRelative(195.7f, 41f)
                lineToRelative(8.2f, -39f)
                close()
                moveToRelative(51f, -87f)
                lineTo(188.5f, 95.7f)
                lineTo(163f, 126.5f)
                lineTo(316.5f, 254.8f)
                lineTo(342f, 224f)
                close()
                moveToRelative(-31.2f, 39.7f)
                lineTo(129.5f, 179f)
                lineTo(112.8f, 215.5f)
                lineTo(294f, 300f)
                lineTo(310.8f, 263.7f)
                close()
                moveTo(262.3f, 32f)
                lineToRelative(-32f, 24f)
                lineToRelative(119.3f, 160.3f)
                lineToRelative(32f, -24f)
                lineToRelative(-119.3f, -160.3f)
                close()
                moveToRelative(20.5f, 328f)
                lineToRelative(-200f, 0f)
                lineToRelative(0f, 39.7f)
                lineToRelative(200f, 0f)
                lineToRelative(0f, -39.7f)
                close()
                moveToRelative(39.7f, 80f)
                lineToRelative(-279.5f, 0f)
                lineToRelative(0f, -120f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 160f)
                lineToRelative(359.5f, 0f)
                lineToRelative(0f, -160f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 120f)
                close()
            }
        }.build()
        return _StackOverflow!!
    }

@Suppress("ObjectPropertyName")
private var _StackOverflow: ImageVector? = null
