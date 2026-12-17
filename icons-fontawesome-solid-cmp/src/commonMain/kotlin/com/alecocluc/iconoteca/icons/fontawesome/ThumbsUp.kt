package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ThumbsUp: ImageVector
    get() {
        if (_ThumbsUp != null) {
            return _ThumbsUp!!
        }
        _ThumbsUp = ImageVector.Builder(
            name = "ThumbsUp",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 160f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-48f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineTo(0f, 192f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(48f, 0f)
                close()
                moveTo(270.6f, 16f)
                curveTo(297.9f, 16f, 320f, 38.1f, 320f, 65.4f)
                lineToRelative(0f, 4.2f)
                curveToRelative(0f, 6.8f, -1.3f, 13.6f, -3.8f, 19.9f)
                lineTo(288f, 160f)
                lineTo(448f, 160f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                curveToRelative(0f, 19.7f, -11.9f, 36.6f, -28.9f, 44f)
                curveToRelative(17f, 7.4f, 28.9f, 24.3f, 28.9f, 44f)
                curveToRelative(0f, 23.4f, -16.8f, 42.9f, -39f, 47.1f)
                curveToRelative(4.4f, 7.3f, 7f, 15.8f, 7f, 24.9f)
                curveToRelative(0f, 22.2f, -15f, 40.8f, -35.4f, 46.3f)
                curveToRelative(2.2f, 5.5f, 3.4f, 11.5f, 3.4f, 17.7f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-87.9f, 0f)
                curveToRelative(-36.3f, 0f, -71.6f, -12.4f, -99.9f, -35.1f)
                lineTo(184f, 435.2f)
                curveToRelative(-15.2f, -12.1f, -24f, -30.5f, -24f, -50f)
                lineToRelative(0f, -186.6f)
                curveToRelative(0f, -14.9f, 3.5f, -29.6f, 10.1f, -42.9f)
                lineTo(226.3f, 43.3f)
                curveTo(234.7f, 26.6f, 251.8f, 16f, 270.6f, 16f)
                close()
            }
        }.build()
        return _ThumbsUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsUp: ImageVector? = null
