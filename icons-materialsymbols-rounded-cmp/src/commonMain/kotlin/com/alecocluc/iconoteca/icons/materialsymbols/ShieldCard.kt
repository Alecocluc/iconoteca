package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ShieldCard: ImageVector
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
                moveTo(367f, 829f)
                quadTo(270f, 766f, 215f, 658.95f)
                quadTo(160f, 551.91f, 160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 221.74f, 170.88f, 206.34f)
                quadTo(181.75f, 190.93f, 199f, 184f)
                lineTo(467f, 84f)
                quadTo(472.71f, 82f, 479.86f, 82f)
                quadTo(487f, 82f, 493f, 84f)
                lineTo(761f, 184f)
                quadTo(778.25f, 190.93f, 789.13f, 206.34f)
                quadTo(800f, 221.74f, 800f, 241f)
                lineTo(800f, 450f)
                quadTo(800f, 462.75f, 791.32f, 471.37f)
                quadTo(782.65f, 480f, 769.82f, 480f)
                quadTo(757f, 480f, 748.5f, 471.37f)
                quadTo(740f, 462.75f, 740f, 450f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 543f, 269f, 633.5f)
                quadTo(318f, 724f, 400f, 778f)
                quadTo(411f, 785f, 413.5f, 797f)
                quadTo(416f, 809f, 409f, 820f)
                quadTo(402f, 831f, 390f, 833.5f)
                quadTo(378f, 836f, 367f, 829f)
                close()
            }
        }.build()
        return _ShieldCard!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCard: ImageVector? = null
