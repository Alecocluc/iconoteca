package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoneyRange: ImageVector
    get() {
        if (_MoneyRange != null) {
            return _MoneyRange!!
        }
        _MoneyRange = ImageVector.Builder(
            name = "MoneyRange",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(195f, 800f)
                lineTo(247f, 853f)
                quadTo(255f, 862f, 255.5f, 874f)
                quadTo(256f, 886f, 247f, 895f)
                quadTo(238f, 904f, 226f, 904f)
                quadTo(214f, 904f, 205f, 895f)
                lineTo(101f, 791f)
                quadTo(96f, 786f, 94f, 780.87f)
                quadTo(92f, 775.73f, 92f, 769.87f)
                quadTo(92f, 764f, 94f, 759f)
                quadTo(96f, 754f, 101f, 749f)
                lineTo(205f, 646f)
                quadTo(214f, 638f, 226f, 637.5f)
                quadTo(238f, 637f, 247f, 645.61f)
                quadTo(256f, 655f, 256f, 667.1f)
                quadTo(256f, 679.2f, 247f, 688f)
                lineTo(195f, 740f)
                lineTo(764f, 740f)
                lineTo(713f, 688f)
                quadTo(704f, 679f, 704.5f, 667f)
                quadTo(705f, 655f, 714f, 646f)
                quadTo(723f, 637f, 735f, 637f)
                quadTo(747f, 637f, 756f, 646f)
                lineTo(859f, 749f)
                quadTo(864f, 754f, 866f, 759.13f)
                quadTo(868f, 764.27f, 868f, 770.13f)
                quadTo(868f, 776f, 866f, 781f)
                quadTo(864f, 786f, 859f, 791f)
                lineTo(755f, 895f)
                quadTo(746f, 904f, 733.84f, 904f)
                quadTo(721.68f, 904f, 712.84f, 895.39f)
                quadTo(704f, 886f, 704f, 873.9f)
                quadTo(704f, 861.8f, 713f, 853f)
                lineTo(766f, 800f)
                lineTo(195f, 800f)
                close()
                moveTo(480.24f, 430f)
                quadTo(522f, 430f, 551f, 400.76f)
                quadTo(580f, 371.53f, 580f, 329.76f)
                quadTo(580f, 288f, 550.76f, 259f)
                quadTo(521.53f, 230f, 479.76f, 230f)
                quadTo(438f, 230f, 409f, 259.24f)
                quadTo(380f, 288.47f, 380f, 330.24f)
                quadTo(380f, 372f, 409.24f, 401f)
                quadTo(438.47f, 430f, 480.24f, 430f)
                close()
                moveTo(180f, 580f)
                quadTo(155.25f, 580f, 137.63f, 562.37f)
                quadTo(120f, 544.75f, 120f, 520f)
                lineTo(120f, 140f)
                quadTo(120f, 115.25f, 137.63f, 97.62f)
                quadTo(155.25f, 80f, 180f, 80f)
                lineTo(780f, 80f)
                quadTo(804.75f, 80f, 822.38f, 97.62f)
                quadTo(840f, 115.25f, 840f, 140f)
                lineTo(840f, 520f)
                quadTo(840f, 544.75f, 822.38f, 562.37f)
                quadTo(804.75f, 580f, 780f, 580f)
                lineTo(180f, 580f)
                close()
                moveTo(180f, 520f)
                lineTo(280f, 520f)
                quadTo(280f, 478f, 251f, 449f)
                quadTo(222f, 420f, 180f, 420f)
                lineTo(180f, 520f)
                close()
                moveTo(680f, 520f)
                lineTo(780f, 520f)
                lineTo(780f, 420f)
                quadTo(738f, 420f, 709f, 449f)
                quadTo(680f, 478f, 680f, 520f)
                close()
                moveTo(780f, 240f)
                lineTo(780f, 140f)
                lineTo(680f, 140f)
                quadTo(680f, 182f, 709f, 211f)
                quadTo(738f, 240f, 780f, 240f)
                close()
                moveTo(180f, 240f)
                quadTo(222f, 240f, 251f, 211f)
                quadTo(280f, 182f, 280f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 240f)
                close()
            }
        }.build()
        return _MoneyRange!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyRange: ImageVector? = null
