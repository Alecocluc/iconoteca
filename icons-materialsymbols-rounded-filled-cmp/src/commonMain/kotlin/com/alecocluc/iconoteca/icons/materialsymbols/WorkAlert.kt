package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WorkAlert: ImageVector
    get() {
        if (_WorkAlert != null) {
            return _WorkAlert!!
        }
        _WorkAlert = ImageVector.Builder(
            name = "WorkAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(584f, 856f)
                quadTo(527f, 799f, 527f, 720f)
                quadTo(527f, 641f, 584f, 584f)
                quadTo(641f, 527f, 720f, 527f)
                quadTo(799f, 527f, 856f, 584f)
                quadTo(913f, 641f, 913f, 720f)
                quadTo(913f, 799f, 856f, 856f)
                quadTo(799f, 913f, 720f, 913f)
                quadTo(641f, 913f, 584f, 856f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 140f)
                quadTo(320f, 117f, 338f, 98.5f)
                quadTo(356f, 80f, 380f, 80f)
                lineTo(580f, 80f)
                quadTo(604f, 80f, 622f, 98.5f)
                quadTo(640f, 117f, 640f, 140f)
                lineTo(640f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 482f)
                quadTo(880f, 496f, 868.5f, 502f)
                quadTo(857f, 508f, 845f, 501f)
                quadTo(816f, 484f, 784.5f, 475.5f)
                quadTo(753f, 467f, 720f, 467f)
                quadTo(616f, 467f, 541.5f, 541.5f)
                quadTo(467f, 616f, 467f, 720f)
                quadTo(467f, 744f, 470.5f, 764.5f)
                quadTo(474f, 785f, 482f, 805f)
                quadTo(487f, 818f, 480f, 829f)
                quadTo(473f, 840f, 459f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(720f, 834f)
                quadTo(729f, 834f, 735.5f, 828f)
                quadTo(742f, 822f, 742f, 812f)
                quadTo(742f, 802f, 735.5f, 796f)
                quadTo(729f, 790f, 720f, 790f)
                quadTo(710f, 790f, 704f, 796f)
                quadTo(698f, 802f, 698f, 812f)
                quadTo(698f, 822f, 704f, 828f)
                quadTo(710f, 834f, 720f, 834f)
                close()
                moveTo(720f, 749f)
                quadTo(728f, 749f, 732.5f, 744f)
                quadTo(737f, 739f, 737f, 731f)
                lineTo(737f, 623f)
                quadTo(737f, 615f, 732f, 610.5f)
                quadTo(727f, 606f, 719f, 606f)
                quadTo(711f, 606f, 706.5f, 611f)
                quadTo(702f, 616f, 702f, 624f)
                lineTo(702f, 732f)
                quadTo(702f, 740f, 707f, 744.5f)
                quadTo(712f, 749f, 720f, 749f)
                close()
            }
        }.build()
        return _WorkAlert!!
    }

@Suppress("ObjectPropertyName")
private var _WorkAlert: ImageVector? = null
