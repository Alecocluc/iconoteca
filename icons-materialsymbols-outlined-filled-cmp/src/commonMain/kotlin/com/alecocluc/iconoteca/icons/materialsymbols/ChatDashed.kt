package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChatDashed: ImageVector
    get() {
        if (_ChatDashed != null) {
            return _ChatDashed!!
        }
        _ChatDashed = ImageVector.Builder(
            name = "ChatDashed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 490f)
                lineTo(80f, 310f)
                lineTo(140f, 310f)
                lineTo(140f, 490f)
                lineTo(80f, 490f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 550f)
                lineTo(140f, 550f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                lineTo(330f, 660f)
                lineTo(330f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(390f, 720f)
                lineTo(390f, 660f)
                lineTo(570f, 660f)
                lineTo(570f, 720f)
                lineTo(390f, 720f)
                close()
                moveTo(630f, 720f)
                lineTo(630f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 550f)
                lineTo(880f, 550f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(630f, 720f)
                close()
                moveTo(820f, 490f)
                lineTo(820f, 310f)
                lineTo(880f, 310f)
                lineTo(880f, 490f)
                lineTo(820f, 490f)
                close()
                moveTo(820f, 251f)
                lineTo(820f, 140f)
                lineTo(630f, 140f)
                lineTo(630f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 251f)
                lineTo(820f, 251f)
                close()
                moveTo(390f, 140f)
                lineTo(390f, 80f)
                lineTo(570f, 80f)
                lineTo(570f, 140f)
                lineTo(390f, 140f)
                close()
                moveTo(80f, 251f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(330f, 80f)
                lineTo(330f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 251f)
                lineTo(80f, 251f)
                close()
            }
        }.build()
        return _ChatDashed!!
    }

@Suppress("ObjectPropertyName")
private var _ChatDashed: ImageVector? = null
