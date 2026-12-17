package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SlideLibrary: ImageVector
    get() {
        if (_SlideLibrary != null) {
            return _SlideLibrary!!
        }
        _SlideLibrary = ImageVector.Builder(
            name = "SlideLibrary",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 800f)
                quadTo(121.13f, 800f, 100.56f, 779.44f)
                quadTo(80f, 758.87f, 80f, 730f)
                lineTo(80f, 280f)
                lineTo(140f, 280f)
                lineTo(140f, 740f)
                lineTo(720f, 740f)
                lineTo(720f, 800f)
                lineTo(150f, 800f)
                close()
                moveTo(310f, 640f)
                quadTo(281.13f, 640f, 260.56f, 619.44f)
                quadTo(240f, 598.87f, 240f, 570f)
                lineTo(240f, 230f)
                quadTo(240f, 201.12f, 260.56f, 180.56f)
                quadTo(281.13f, 160f, 310f, 160f)
                lineTo(658f, 160f)
                lineTo(598f, 220f)
                lineTo(300f, 220f)
                lineTo(300f, 580f)
                lineTo(820f, 580f)
                lineTo(820f, 282f)
                lineTo(880f, 222f)
                lineTo(880f, 570f)
                quadTo(880f, 598.87f, 859.44f, 619.44f)
                quadTo(838.88f, 640f, 810f, 640f)
                lineTo(310f, 640f)
                close()
                moveTo(540f, 471f)
                quadTo(519f, 471f, 501f, 462f)
                quadTo(483f, 453f, 470f, 436f)
                quadTo(484f, 436f, 494.5f, 425.5f)
                quadTo(505f, 415f, 505f, 401f)
                quadTo(505f, 379.33f, 520.44f, 364.17f)
                quadTo(535.88f, 349f, 557.94f, 349f)
                quadTo(580f, 349f, 595f, 364.24f)
                quadTo(610f, 379.48f, 610f, 401.26f)
                quadTo(610f, 430f, 589.44f, 450.5f)
                quadTo(568.88f, 471f, 540f, 471f)
                close()
                moveTo(659f, 357f)
                lineTo(602f, 300f)
                lineTo(777f, 127f)
                quadTo(781.64f, 122f, 787.82f, 122f)
                quadTo(794f, 122f, 798.89f, 126.89f)
                lineTo(833.11f, 161.11f)
                quadTo(838f, 166f, 838f, 172.18f)
                quadTo(838f, 178.36f, 833f, 183f)
                lineTo(659f, 357f)
                close()
            }
        }.build()
        return _SlideLibrary!!
    }

@Suppress("ObjectPropertyName")
private var _SlideLibrary: ImageVector? = null
