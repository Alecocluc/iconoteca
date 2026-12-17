package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileSpeaker: ImageVector
    get() {
        if (_MobileSpeaker != null) {
            return _MobileSpeaker!!
        }
        _MobileSpeaker = ImageVector.Builder(
            name = "MobileSpeaker",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 820f)
                lineTo(180f, 140f)
                lineTo(180f, 820f)
                close()
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 140f)
                quadTo(120f, 116f, 138f, 98f)
                quadTo(156f, 80f, 180f, 80f)
                lineTo(578f, 80f)
                quadTo(602f, 80f, 620f, 98f)
                quadTo(638f, 116f, 638f, 140f)
                lineTo(638f, 350f)
                lineTo(578f, 410f)
                lineTo(578f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 820f)
                lineTo(427f, 820f)
                lineTo(487f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(358f, 760f)
                lineTo(358f, 620f)
                lineTo(452f, 620f)
                lineTo(578f, 494f)
                lineTo(578f, 886f)
                lineTo(452f, 760f)
                lineTo(358f, 760f)
                close()
                moveTo(678f, 793f)
                lineTo(678f, 587f)
                quadTo(709f, 599f, 729f, 626.9f)
                quadTo(749f, 654.8f, 749f, 689.9f)
                quadTo(749f, 725f, 729f, 753f)
                quadTo(709f, 781f, 678f, 793f)
                close()
                moveTo(678f, 927f)
                lineTo(678f, 866.37f)
                quadTo(741f, 855f, 780f, 805.14f)
                quadTo(819f, 755.27f, 819f, 690f)
                quadTo(819f, 626f, 780f, 576f)
                quadTo(741f, 526f, 678f, 515.28f)
                lineTo(678f, 454f)
                quadTo(766f, 465f, 822.5f, 533f)
                quadTo(879f, 601f, 879f, 690f)
                quadTo(879f, 779f, 822.5f, 847f)
                quadTo(766f, 915f, 678f, 927f)
                close()
                moveTo(400f, 271f)
                quadTo(409f, 262f, 409f, 250f)
                quadTo(409f, 238f, 400f, 229f)
                quadTo(391f, 220f, 379f, 220f)
                quadTo(367f, 220f, 358f, 229f)
                quadTo(349f, 238f, 349f, 250f)
                quadTo(349f, 262f, 358f, 271f)
                quadTo(367f, 280f, 379f, 280f)
                quadTo(391f, 280f, 400f, 271f)
                close()
            }
        }.build()
        return _MobileSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _MobileSpeaker: ImageVector? = null
