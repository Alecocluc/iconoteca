package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CommentBank: ImageVector
    get() {
        if (_CommentBank != null) {
            return _CommentBank!!
        }
        _CommentBank = ImageVector.Builder(
            name = "CommentBank",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(716f, 140f)
                lineTo(716f, 388f)
                quadTo(716f, 396f, 709f, 401f)
                quadTo(702f, 406f, 694f, 402f)
                lineTo(630f, 368f)
                quadTo(624.55f, 366f, 619.77f, 366f)
                quadTo(615f, 366f, 610f, 368f)
                lineTo(545f, 402f)
                quadTo(537f, 406f, 530f, 401f)
                quadTo(523f, 396f, 523f, 388f)
                lineTo(523f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                lineTo(820f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _CommentBank!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBank: ImageVector? = null
