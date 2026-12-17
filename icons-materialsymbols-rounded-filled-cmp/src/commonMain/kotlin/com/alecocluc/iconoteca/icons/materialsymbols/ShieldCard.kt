package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShieldCard: ImageVector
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
                moveTo(160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 222f, 171f, 206.5f)
                quadTo(182f, 191f, 199f, 184f)
                lineTo(467f, 84f)
                quadTo(473f, 82f, 480f, 82f)
                quadTo(487f, 82f, 493f, 84f)
                lineTo(761f, 184f)
                quadTo(778f, 191f, 789f, 206.5f)
                quadTo(800f, 222f, 800f, 241f)
                lineTo(800f, 450f)
                quadTo(800f, 463f, 791.5f, 471.5f)
                quadTo(783f, 480f, 770f, 480f)
                lineTo(520f, 480f)
                quadTo(472f, 480f, 436f, 516f)
                quadTo(400f, 552f, 400f, 600f)
                lineTo(401f, 789f)
                quadTo(403f, 809f, 385.5f, 819f)
                quadTo(368f, 829f, 351f, 818f)
                quadTo(264f, 755f, 212f, 653f)
                quadTo(160f, 551f, 160f, 437f)
                close()
            }
        }.build()
        return _ShieldCard!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCard: ImageVector? = null
