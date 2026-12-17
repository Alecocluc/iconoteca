package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CameraRoll: ImageVector
    get() {
        if (_CameraRoll != null) {
            return _CameraRoll!!
        }
        _CameraRoll = ImageVector.Builder(
            name = "CameraRoll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 880f)
                quadTo(115.25f, 880f, 97.63f, 862.37f)
                quadTo(80f, 844.75f, 80f, 820f)
                lineTo(80f, 180f)
                quadTo(80f, 155.25f, 97.63f, 137.62f)
                quadTo(115.25f, 120f, 140f, 120f)
                lineTo(200f, 120f)
                lineTo(200f, 80f)
                quadTo(200f, 63f, 211.5f, 51.5f)
                quadTo(223f, 40f, 240f, 40f)
                lineTo(400f, 40f)
                quadTo(417f, 40f, 428.5f, 51.5f)
                quadTo(440f, 63f, 440f, 80f)
                lineTo(440f, 120f)
                lineTo(500f, 120f)
                quadTo(524.75f, 120f, 542.38f, 137.62f)
                quadTo(560f, 155.25f, 560f, 180f)
                lineTo(560f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 800f)
                lineTo(560f, 800f)
                lineTo(560f, 820f)
                quadTo(560f, 844.75f, 542.38f, 862.37f)
                quadTo(524.75f, 880f, 500f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(500f, 820f)
                lineTo(500f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 260f)
                lineTo(500f, 260f)
                lineTo(500f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 820f)
                close()
                moveTo(380f, 680f)
                lineTo(440f, 680f)
                lineTo(440f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 680f)
                close()
                moveTo(380f, 380f)
                lineTo(440f, 380f)
                lineTo(440f, 320f)
                lineTo(380f, 320f)
                lineTo(380f, 380f)
                close()
                moveTo(540f, 680f)
                lineTo(600f, 680f)
                lineTo(600f, 620f)
                lineTo(540f, 620f)
                lineTo(540f, 680f)
                close()
                moveTo(540f, 380f)
                lineTo(600f, 380f)
                lineTo(600f, 320f)
                lineTo(540f, 320f)
                lineTo(540f, 380f)
                close()
                moveTo(700f, 680f)
                lineTo(760f, 680f)
                lineTo(760f, 620f)
                lineTo(700f, 620f)
                lineTo(700f, 680f)
                close()
                moveTo(700f, 380f)
                lineTo(760f, 380f)
                lineTo(760f, 320f)
                lineTo(700f, 320f)
                lineTo(700f, 380f)
                close()
                moveTo(320f, 500f)
                close()
            }
        }.build()
        return _CameraRoll!!
    }

@Suppress("ObjectPropertyName")
private var _CameraRoll: ImageVector? = null
