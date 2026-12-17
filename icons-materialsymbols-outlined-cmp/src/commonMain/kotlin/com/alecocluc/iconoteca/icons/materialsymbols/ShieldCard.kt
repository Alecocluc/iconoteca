package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShieldCard: ImageVector
    get() {
        if (_ShieldCard != null) {
            return _ShieldCard!!
        }
        _ShieldCard = ImageVector.Builder(
            name = "ShieldCard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 880f)
                quadTo(496f, 880f, 478f, 862f)
                quadTo(460f, 844f, 460f, 820f)
                lineTo(460f, 600f)
                quadTo(460f, 576f, 478f, 558f)
                quadTo(496f, 540f, 520f, 540f)
                lineTo(860f, 540f)
                quadTo(884f, 540f, 902f, 558f)
                quadTo(920f, 576f, 920f, 600f)
                lineTo(920f, 820f)
                quadTo(920f, 844f, 902f, 862f)
                quadTo(884f, 880f, 860f, 880f)
                lineTo(520f, 880f)
                close()
                moveTo(520f, 820f)
                lineTo(860f, 820f)
                lineTo(860f, 720f)
                lineTo(520f, 720f)
                lineTo(520f, 820f)
                close()
                moveTo(520f, 660f)
                lineTo(860f, 660f)
                lineTo(860f, 600f)
                lineTo(520f, 600f)
                lineTo(520f, 660f)
                close()
                moveTo(480f, 461f)
                close()
                moveTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 480f)
                lineTo(740f, 480f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 543f, 269f, 633.5f)
                quadTo(318f, 724f, 400f, 778f)
                lineTo(400f, 820f)
                quadTo(400f, 828f, 401f, 835f)
                quadTo(402f, 842f, 404f, 850f)
                quadTo(295f, 794f, 227.5f, 681f)
                quadTo(160f, 568f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                close()
            }
        }.build()
        return _ShieldCard!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCard: ImageVector? = null
