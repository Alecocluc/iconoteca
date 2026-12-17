package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HeapSnapshotMultiple: ImageVector
    get() {
        if (_HeapSnapshotMultiple != null) {
            return _HeapSnapshotMultiple!!
        }
        _HeapSnapshotMultiple = ImageVector.Builder(
            name = "HeapSnapshotMultiple",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 457.5f)
                quadTo(470f, 446f, 470f, 429f)
                quadTo(470f, 412f, 458.5f, 400.5f)
                quadTo(447f, 389f, 430f, 389f)
                quadTo(413f, 389f, 401.5f, 400.5f)
                quadTo(390f, 412f, 390f, 429f)
                quadTo(390f, 446f, 401.5f, 457.5f)
                quadTo(413f, 469f, 430f, 469f)
                quadTo(447f, 469f, 458.5f, 457.5f)
                close()
                moveTo(437f, 645f)
                lineTo(646f, 436f)
                lineTo(603f, 393f)
                lineTo(394f, 602f)
                lineTo(437f, 645f)
                close()
                moveTo(638.5f, 637.5f)
                quadTo(650f, 626f, 650f, 609f)
                quadTo(650f, 592f, 638.5f, 580.5f)
                quadTo(627f, 569f, 610f, 569f)
                quadTo(593f, 569f, 581.5f, 580.5f)
                quadTo(570f, 592f, 570f, 609f)
                quadTo(570f, 626f, 581.5f, 637.5f)
                quadTo(593f, 649f, 610f, 649f)
                quadTo(627f, 649f, 638.5f, 637.5f)
                close()
                moveTo(780f, 800f)
                lineTo(260f, 800f)
                quadTo(236f, 800f, 218f, 782f)
                quadTo(200f, 764f, 200f, 740f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(608f, 40f)
                lineTo(840f, 272f)
                lineTo(840f, 740f)
                quadTo(840f, 764f, 822f, 782f)
                quadTo(804f, 800f, 780f, 800f)
                close()
                moveTo(578f, 298f)
                lineTo(780f, 298f)
                lineTo(578f, 100f)
                lineTo(578f, 298f)
                close()
                moveTo(140f, 920f)
                quadTo(116f, 920f, 98f, 902f)
                quadTo(80f, 884f, 80f, 860f)
                lineTo(80f, 241f)
                lineTo(140f, 241f)
                lineTo(140f, 860f)
                lineTo(638f, 860f)
                lineTo(638f, 920f)
                lineTo(140f, 920f)
                close()
            }
        }.build()
        return _HeapSnapshotMultiple!!
    }

@Suppress("ObjectPropertyName")
private var _HeapSnapshotMultiple: ImageVector? = null
