package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ForwardToInbox: ImageVector
    get() {
        if (_ForwardToInbox != null) {
            return _ForwardToInbox!!
        }
        _ForwardToInbox = ImageVector.Builder(
            name = "ForwardToInbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 498f)
                lineTo(140f, 275f)
                lineTo(140f, 740f)
                lineTo(530f, 740f)
                lineTo(530f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 530f)
                lineTo(820f, 530f)
                lineTo(820f, 275f)
                lineTo(480f, 498f)
                close()
                moveTo(480f, 438f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(480f, 438f)
                close()
                moveTo(774f, 916f)
                lineTo(732f, 874f)
                lineTo(805f, 800f)
                lineTo(590f, 800f)
                lineTo(590f, 740f)
                lineTo(805f, 740f)
                lineTo(731f, 666f)
                lineTo(774f, 624f)
                lineTo(920f, 770f)
                lineTo(774f, 916f)
                close()
                moveTo(140f, 275f)
                lineTo(140f, 774f)
                lineTo(140f, 530f)
                lineTo(140f, 534f)
                lineTo(140f, 220f)
                lineTo(140f, 275f)
                close()
            }
        }.build()
        return _ForwardToInbox!!
    }

@Suppress("ObjectPropertyName")
private var _ForwardToInbox: ImageVector? = null
