package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChessQueen: ImageVector
    get() {
        if (_ChessQueen != null) {
            return _ChessQueen!!
        }
        _ChessQueen = ImageVector.Builder(
            name = "ChessQueen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(276f, 840f)
                quadTo(254.15f, 840f, 237.58f, 826.5f)
                quadTo(221f, 813f, 217f, 791f)
                lineTo(136f, 342f)
                quadTo(101f, 355f, 70.5f, 334f)
                quadTo(40f, 313f, 40f, 275f)
                quadTo(40f, 245.3f, 60.8f, 224.15f)
                quadTo(81.59f, 203f, 110.8f, 203f)
                quadTo(140f, 203f, 161f, 224.15f)
                quadTo(182f, 245.3f, 182f, 275f)
                quadTo(182f, 290.11f, 176.5f, 303.05f)
                quadTo(171f, 316f, 161f, 326f)
                quadTo(187.21f, 343.33f, 214.01f, 354.67f)
                quadTo(240.81f, 366f, 270.59f, 366f)
                quadTo(323f, 366f, 365f, 336f)
                quadTo(407f, 306f, 433f, 260f)
                lineTo(456f, 218f)
                quadTo(435f, 210f, 422f, 192f)
                quadTo(409f, 174f, 409f, 151f)
                quadTo(409f, 121.71f, 429.8f, 100.86f)
                quadTo(450.59f, 80f, 479.8f, 80f)
                quadTo(509f, 80f, 530f, 100.86f)
                quadTo(551f, 121.71f, 551f, 151f)
                quadTo(551f, 174f, 538f, 192f)
                quadTo(525f, 210f, 504f, 218f)
                lineTo(527f, 260f)
                quadTo(553f, 306f, 595.5f, 336f)
                quadTo(638f, 366f, 690.49f, 366f)
                quadTo(720.32f, 366f, 747.16f, 354.5f)
                quadTo(774f, 343f, 800f, 327f)
                quadTo(789f, 317f, 783.5f, 303.54f)
                quadTo(778f, 290.08f, 778f, 275f)
                quadTo(778f, 245.3f, 798.8f, 224.15f)
                quadTo(819.59f, 203f, 848.8f, 203f)
                quadTo(878f, 203f, 899f, 224.15f)
                quadTo(920f, 245.3f, 920f, 275f)
                quadTo(920f, 312f, 890.5f, 333f)
                quadTo(861f, 354f, 827f, 343f)
                lineTo(744f, 791f)
                quadTo(740f, 812f, 723.42f, 826f)
                quadTo(706.85f, 840f, 685f, 840f)
                lineTo(276f, 840f)
                close()
                moveTo(276f, 780f)
                lineTo(684f, 780f)
                lineTo(750f, 419f)
                quadTo(735f, 422f, 720f, 424.5f)
                quadTo(705f, 427f, 690f, 427f)
                quadTo(624f, 427f, 569.5f, 392f)
                quadTo(515f, 357f, 480f, 300f)
                quadTo(445f, 356f, 391f, 391.5f)
                quadTo(337f, 427f, 271f, 427f)
                quadTo(255f, 427f, 240f, 424.5f)
                quadTo(225f, 422f, 210f, 420f)
                lineTo(276f, 780f)
                close()
                moveTo(480f, 780f)
                close()
            }
        }.build()
        return _ChessQueen!!
    }

@Suppress("ObjectPropertyName")
private var _ChessQueen: ImageVector? = null
