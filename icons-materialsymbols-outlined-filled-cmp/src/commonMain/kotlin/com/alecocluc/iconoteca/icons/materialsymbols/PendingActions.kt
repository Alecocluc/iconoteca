package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PendingActions: ImageVector
    get() {
        if (_PendingActions != null) {
            return _PendingActions!!
        }
        _PendingActions = ImageVector.Builder(
            name = "PendingActions",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(557.5f, 824.5f)
                quadTo(502f, 769f, 502f, 691f)
                quadTo(502f, 613f, 557.5f, 557.5f)
                quadTo(613f, 502f, 691f, 502f)
                quadTo(769f, 502f, 824.5f, 557.5f)
                quadTo(880f, 613f, 880f, 691f)
                quadTo(880f, 769f, 824.5f, 824.5f)
                quadTo(769f, 880f, 691f, 880f)
                quadTo(613f, 880f, 557.5f, 824.5f)
                close()
                moveTo(749.24f, 792f)
                lineTo(777f, 764f)
                lineTo(702f, 689f)
                lineTo(702f, 577f)
                lineTo(663f, 577f)
                lineTo(663f, 703f)
                lineTo(749.24f, 792f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 154f, 137f, 137f)
                quadTo(154f, 120f, 180f, 120f)
                lineTo(382f, 120f)
                quadTo(389f, 85f, 416.5f, 62.5f)
                quadTo(444f, 40f, 480f, 40f)
                quadTo(516f, 40f, 543.5f, 62.5f)
                quadTo(571f, 85f, 578f, 120f)
                lineTo(780f, 120f)
                quadTo(806f, 120f, 823f, 137f)
                quadTo(840f, 154f, 840f, 180f)
                lineTo(840f, 488f)
                quadTo(825f, 479f, 810.48f, 472.52f)
                quadTo(795.97f, 466.04f, 780f, 461f)
                lineTo(780f, 180f)
                lineTo(720f, 180f)
                lineTo(720f, 270f)
                lineTo(240f, 270f)
                lineTo(240f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(460f, 780f)
                quadTo(465f, 795f, 472f, 809.5f)
                quadTo(479f, 824f, 489f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(508.5f, 168.5f)
                quadTo(520f, 157f, 520f, 140f)
                quadTo(520f, 123f, 508.5f, 111.5f)
                quadTo(497f, 100f, 480f, 100f)
                quadTo(463f, 100f, 451.5f, 111.5f)
                quadTo(440f, 123f, 440f, 140f)
                quadTo(440f, 157f, 451.5f, 168.5f)
                quadTo(463f, 180f, 480f, 180f)
                quadTo(497f, 180f, 508.5f, 168.5f)
                close()
            }
        }.build()
        return _PendingActions!!
    }

@Suppress("ObjectPropertyName")
private var _PendingActions: ImageVector? = null
