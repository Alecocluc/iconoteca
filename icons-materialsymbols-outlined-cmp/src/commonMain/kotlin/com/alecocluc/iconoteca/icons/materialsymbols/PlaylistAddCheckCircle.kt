package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PlaylistAddCheckCircle: ImageVector
    get() {
        if (_PlaylistAddCheckCircle != null) {
            return _PlaylistAddCheckCircle!!
        }
        _PlaylistAddCheckCircle = ImageVector.Builder(
            name = "PlaylistAddCheckCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(562f, 721f)
                lineTo(746f, 536f)
                lineTo(704f, 494f)
                lineTo(562f, 636f)
                lineTo(506f, 579f)
                lineTo(463f, 622f)
                lineTo(562f, 721f)
                close()
                moveTo(290f, 600f)
                lineTo(390f, 600f)
                lineTo(390f, 530f)
                lineTo(290f, 530f)
                lineTo(290f, 600f)
                close()
                moveTo(290f, 470f)
                lineTo(550f, 470f)
                lineTo(550f, 410f)
                lineTo(290f, 410f)
                lineTo(290f, 470f)
                close()
                moveTo(290f, 350f)
                lineTo(550f, 350f)
                lineTo(550f, 290f)
                lineTo(290f, 290f)
                lineTo(290f, 350f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _PlaylistAddCheckCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistAddCheckCircle: ImageVector? = null
