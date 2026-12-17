package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Ward: ImageVector
    get() {
        if (_Ward != null) {
            return _Ward!!
        }
        _Ward = ImageVector.Builder(
            name = "Ward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 140f)
                lineTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(220f, 80f)
                lineTo(220f, 880f)
                lineTo(160f, 880f)
                lineTo(160f, 140f)
                close()
                moveTo(280f, 880f)
                lineTo(280f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(340f, 435f)
                quadTo(360f, 418f, 385.5f, 409f)
                quadTo(411f, 400f, 440f, 400f)
                lineTo(640f, 400f)
                quadTo(669f, 400f, 694.5f, 409f)
                quadTo(720f, 418f, 740f, 435f)
                lineTo(740f, 140f)
                lineTo(340f, 140f)
                lineTo(340f, 435f)
                close()
                moveTo(490.5f, 329.41f)
                quadTo(470f, 308.82f, 470f, 279.91f)
                quadTo(470f, 251f, 490.59f, 230.5f)
                quadTo(511.18f, 210f, 540.09f, 210f)
                quadTo(569f, 210f, 589.5f, 230.59f)
                quadTo(610f, 251.18f, 610f, 280.09f)
                quadTo(610f, 309f, 589.41f, 329.5f)
                quadTo(568.82f, 350f, 539.91f, 350f)
                quadTo(511f, 350f, 490.5f, 329.41f)
                close()
                moveTo(340f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 560f)
                quadTo(740f, 518f, 711f, 489f)
                quadTo(682f, 460f, 640f, 460f)
                lineTo(440f, 460f)
                quadTo(398f, 460f, 369f, 489f)
                quadTo(340f, 518f, 340f, 560f)
                lineTo(340f, 820f)
                close()
                moveTo(510f, 750f)
                lineTo(570f, 750f)
                lineTo(570f, 670f)
                lineTo(650f, 670f)
                lineTo(650f, 610f)
                lineTo(570f, 610f)
                lineTo(570f, 530f)
                lineTo(510f, 530f)
                lineTo(510f, 610f)
                lineTo(430f, 610f)
                lineTo(430f, 670f)
                lineTo(510f, 670f)
                lineTo(510f, 750f)
                close()
                moveTo(340f, 820f)
                lineTo(740f, 820f)
                lineTo(340f, 820f)
                close()
            }
        }.build()
        return _Ward!!
    }

@Suppress("ObjectPropertyName")
private var _Ward: ImageVector? = null
