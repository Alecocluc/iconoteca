package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CommentAlt: ImageVector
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
                moveTo(203.7f, 512.9f)
                reflectiveCurveToRelative(0f, 0f, 0f, 0f)
                lineToRelative(-37.8f, 26.7f)
                curveToRelative(-7.3f, 5.2f, -16.9f, 5.8f, -24.9f, 1.7f)
                reflectiveCurveTo(128f, 529f, 128f, 520f)
                lineToRelative(0f, -72f)
                lineToRelative(-32f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineTo(0f, 128f)
                curveTo(0f, 75f, 43f, 32f, 96f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                lineToRelative(-120.4f, 0f)
                lineToRelative(-91.9f, 64.9f)
                close()
                moveToRelative(64.3f, -104.1f)
                curveToRelative(8.1f, -5.7f, 17.8f, -8.8f, 27.7f, -8.8f)
                lineTo(416f, 400f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(96f, 80f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(56f, 0f)
                curveToRelative(10.4f, 0f, 19.3f, 6.6f, 22.6f, 15.9f)
                curveToRelative(0.9f, 2.5f, 1.4f, 5.2f, 1.4f, 8.1f)
                lineToRelative(0f, 49.7f)
                curveToRelative(32.7f, -23.1f, 63.3f, -44.7f, 91.9f, -64.9f)
                close()
            }
        }.build()
        return _CommentAlt!!
    }

@Suppress("ObjectPropertyName")
private var _CommentAlt: ImageVector? = null
