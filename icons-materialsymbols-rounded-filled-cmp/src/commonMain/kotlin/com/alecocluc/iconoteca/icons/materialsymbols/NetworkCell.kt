package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NetworkCell: ImageVector
    get() {
        if (_NetworkCell != null) {
            return _NetworkCell!!
        }
        _NetworkCell = ImageVector.Builder(
            name = "NetworkCell",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 880f)
                quadTo(138f, 880f, 130f, 870.5f)
                quadTo(122f, 861f, 122f, 850f)
                quadTo(122f, 845f, 124f, 839.5f)
                quadTo(126f, 834f, 131f, 829f)
                lineTo(829f, 131f)
                quadTo(834f, 126f, 839.5f, 124f)
                quadTo(845f, 122f, 850f, 122f)
                quadTo(861f, 122f, 870.5f, 130f)
                quadTo(880f, 138f, 880f, 152f)
                lineTo(880f, 835f)
                quadTo(880f, 854f, 867f, 867f)
                quadTo(854f, 880f, 835f, 880f)
                lineTo(152f, 880f)
                close()
                moveTo(686f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 224f)
                lineTo(686f, 358f)
                lineTo(686f, 820f)
                close()
            }
        }.build()
        return _NetworkCell!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkCell: ImageVector? = null
