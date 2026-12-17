package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FamilyLink: ImageVector
    get() {
        if (_FamilyLink != null) {
            return _FamilyLink!!
        }
        _FamilyLink = ImageVector.Builder(
            name = "FamilyLink",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 777f)
                lineTo(780f, 380f)
                lineTo(500f, 100f)
                lineTo(220f, 380f)
                lineTo(500f, 777f)
                close()
                moveTo(500f, 438f)
                close()
                moveTo(400f, 913f)
                quadTo(352f, 913f, 313f, 884.5f)
                quadTo(274f, 856f, 256f, 808f)
                quadTo(246f, 781f, 227.61f, 765.5f)
                quadTo(209.23f, 750f, 186f, 750f)
                quadTo(169f, 750f, 152.5f, 757.5f)
                quadTo(136f, 765f, 121f, 779f)
                quadTo(117f, 783f, 112.2f, 785f)
                quadTo(107.4f, 787f, 101f, 787f)
                quadTo(89f, 787f, 80f, 778f)
                quadTo(71f, 769f, 71f, 756.76f)
                quadTo(71f, 751f, 73f, 745.71f)
                quadTo(75f, 740.41f, 80f, 736f)
                quadTo(102f, 714f, 129.26f, 702f)
                quadTo(156.51f, 690f, 186f, 690f)
                quadTo(228f, 690f, 262.5f, 717f)
                quadTo(297f, 744f, 315f, 791f)
                quadTo(326f, 820f, 349.05f, 836.5f)
                quadTo(372.1f, 853f, 400f, 853f)
                quadTo(419f, 853f, 435.5f, 846f)
                quadTo(452f, 839f, 463f, 827f)
                lineTo(172f, 415f)
                quadTo(165.6f, 406.79f, 162.8f, 397.84f)
                quadTo(160f, 388.89f, 160f, 379.94f)
                quadTo(160f, 368f, 164.5f, 357.04f)
                quadTo(169f, 346.07f, 178f, 337f)
                lineTo(458f, 57f)
                quadTo(466.05f, 48.87f, 477.02f, 44.43f)
                quadTo(488f, 40f, 500f, 40f)
                quadTo(512f, 40f, 522.98f, 44.43f)
                quadTo(533.95f, 48.87f, 542f, 57f)
                lineTo(822f, 337f)
                quadTo(831f, 346.05f, 835.5f, 356.99f)
                quadTo(840f, 367.93f, 840f, 380f)
                quadTo(840f, 390f, 837f, 398.5f)
                quadTo(834f, 407f, 829f, 415f)
                lineTo(516f, 857f)
                quadTo(497f, 883f, 466.5f, 898f)
                quadTo(436f, 913f, 400f, 913f)
                close()
            }
        }.build()
        return _FamilyLink!!
    }

@Suppress("ObjectPropertyName")
private var _FamilyLink: ImageVector? = null
