package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.InboxTextAsterisk: ImageVector
    get() {
        if (_InboxTextAsterisk != null) {
            return _InboxTextAsterisk!!
        }
        _InboxTextAsterisk = ImageVector.Builder(
            name = "InboxTextAsterisk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(664f, 819f)
                lineTo(616f, 784f)
                lineTo(680f, 696f)
                lineTo(576f, 662f)
                lineTo(595f, 605f)
                lineTo(698f, 638f)
                lineTo(698f, 530f)
                lineTo(758f, 530f)
                lineTo(758f, 638f)
                lineTo(862f, 605f)
                lineTo(880f, 662f)
                lineTo(777f, 696f)
                lineTo(841f, 784f)
                lineTo(792f, 819f)
                lineTo(728f, 731f)
                lineTo(664f, 819f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 427f)
                quadTo(826f, 421f, 811f, 416f)
                quadTo(796f, 411f, 780f, 408f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 584f)
                lineTo(350f, 584f)
                quadTo(369f, 613f, 393.5f, 634f)
                quadTo(418f, 655f, 448f, 663f)
                quadTo(446f, 679f, 447f, 694f)
                quadTo(448f, 709f, 450f, 724f)
                quadTo(413f, 718f, 380f, 697.5f)
                quadTo(347f, 677f, 326f, 644f)
                lineTo(180f, 644f)
                lineTo(180f, 780f)
                lineTo(464f, 780f)
                quadTo(470f, 796f, 477.5f, 811f)
                quadTo(485f, 826f, 495f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(464f, 780f)
                lineTo(180f, 780f)
                close()
                moveTo(277f, 340f)
                lineTo(683f, 340f)
                lineTo(683f, 280f)
                lineTo(277f, 280f)
                lineTo(277f, 340f)
                close()
                moveTo(277f, 484f)
                lineTo(531f, 484f)
                quadTo(551f, 464f, 573.5f, 449.5f)
                quadTo(596f, 435f, 622f, 424f)
                lineTo(277f, 424f)
                lineTo(277f, 484f)
                close()
            }
        }.build()
        return _InboxTextAsterisk!!
    }

@Suppress("ObjectPropertyName")
private var _InboxTextAsterisk: ImageVector? = null
