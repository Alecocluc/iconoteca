package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CommentAlt: ImageVector
    get() {
        if (_CommentAlt != null) {
            return _CommentAlt!!
        }
        _CommentAlt = ImageVector.Builder(
            name = "CommentAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 352f)
                lineTo(0f, 128f)
                curveTo(0f, 75f, 43f, 32f, 96f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                lineToRelative(-120f, 0f)
                curveToRelative(-5.2f, 0f, -10.2f, 1.7f, -14.4f, 4.8f)
                lineTo(166.4f, 539.2f)
                curveToRelative(-4.2f, 3.1f, -9.2f, 4.8f, -14.4f, 4.8f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -72f)
                lineToRelative(-32f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                close()
            }
        }.build()
        return _CommentAlt!!
    }

@Suppress("ObjectPropertyName")
private var _CommentAlt: ImageVector? = null
