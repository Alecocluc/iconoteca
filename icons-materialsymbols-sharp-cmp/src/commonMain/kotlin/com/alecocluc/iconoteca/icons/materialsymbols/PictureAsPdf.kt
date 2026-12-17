package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PictureAsPdf: ImageVector
    get() {
        if (_PictureAsPdf != null) {
            return _PictureAsPdf!!
        }
        _PictureAsPdf = ImageVector.Builder(
            name = "PictureAsPdf",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(331f, 529f)
                lineTo(368f, 529f)
                lineTo(368f, 446f)
                lineTo(438f, 446f)
                lineTo(453f, 431f)
                lineTo(453f, 339f)
                lineTo(438f, 324f)
                lineTo(331f, 324f)
                lineTo(331f, 529f)
                close()
                moveTo(368f, 409f)
                lineTo(368f, 361f)
                lineTo(416f, 361f)
                lineTo(416f, 409f)
                lineTo(368f, 409f)
                close()
                moveTo(497f, 529f)
                lineTo(603f, 529f)
                lineTo(618f, 514f)
                lineTo(618f, 339f)
                lineTo(603f, 324f)
                lineTo(497f, 324f)
                lineTo(497f, 529f)
                close()
                moveTo(534f, 492f)
                lineTo(534f, 361f)
                lineTo(581f, 361f)
                lineTo(581f, 492f)
                lineTo(534f, 492f)
                close()
                moveTo(667f, 529f)
                lineTo(704f, 529f)
                lineTo(704f, 446f)
                lineTo(754f, 446f)
                lineTo(754f, 409f)
                lineTo(704f, 409f)
                lineTo(704f, 361f)
                lineTo(754f, 361f)
                lineTo(754f, 324f)
                lineTo(667f, 324f)
                lineTo(667f, 529f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(260f, 140f)
                lineTo(260f, 700f)
                lineTo(260f, 140f)
                close()
            }
        }.build()
        return _PictureAsPdf!!
    }

@Suppress("ObjectPropertyName")
private var _PictureAsPdf: ImageVector? = null
