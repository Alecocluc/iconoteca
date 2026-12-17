package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SignsPost: ImageVector
    get() {
        if (_SignsPost != null) {
            return _SignsPost!!
        }
        _SignsPost = ImageVector.Builder(
            name = "SignsPost",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256.4f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-160f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(160f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-153.4f, 0f)
                curveToRelative(-4.2f, 0f, -8.3f, 1.7f, -11.3f, 4.7f)
                lineToRelative(-48f, 48f)
                curveToRelative(-6.2f, 6.2f, -6.2f, 16.4f, 0f, 22.6f)
                lineToRelative(48f, 48f)
                curveToRelative(3f, 3f, 7.1f, 4.7f, 11.3f, 4.7f)
                lineToRelative(153.4f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                lineToRelative(160f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-160f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(153.4f, 0f)
                curveToRelative(4.2f, 0f, 8.3f, -1.7f, 11.3f, -4.7f)
                lineToRelative(48f, -48f)
                curveToRelative(6.2f, -6.2f, 6.2f, -16.4f, 0f, -22.6f)
                lineToRelative(-48f, -48f)
                curveToRelative(-3f, -3f, -7.1f, -4.7f, -11.3f, -4.7f)
                lineToRelative(-153.4f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
            }
        }.build()
        return _SignsPost!!
    }

@Suppress("ObjectPropertyName")
private var _SignsPost: ImageVector? = null
