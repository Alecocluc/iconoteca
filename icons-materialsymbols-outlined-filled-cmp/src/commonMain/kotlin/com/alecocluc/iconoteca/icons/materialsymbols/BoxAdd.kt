package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BoxAdd: ImageVector
    get() {
        if (_BoxAdd != null) {
            return _BoxAdd!!
        }
        _BoxAdd = ImageVector.Builder(
            name = "BoxAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 251f)
                quadTo(120f, 241.12f, 123f, 231.94f)
                quadTo(126f, 222.76f, 132f, 215f)
                lineTo(184f, 144f)
                quadTo(192f, 133f, 204.94f, 126.5f)
                quadTo(217.88f, 120f, 232f, 120f)
                lineTo(727f, 120f)
                quadTo(741.12f, 120f, 754.06f, 126.5f)
                quadTo(767f, 133f, 775f, 144f)
                lineTo(828f, 215f)
                quadTo(834f, 222.76f, 837f, 231.94f)
                quadTo(840f, 241.12f, 840f, 251f)
                lineTo(840f, 486f)
                quadTo(821f, 479f, 801.98f, 475.5f)
                quadTo(782.97f, 472f, 763f, 472f)
                quadTo(728f, 472f, 697f, 482f)
                quadTo(666f, 492f, 640f, 510f)
                lineTo(640f, 286f)
                lineTo(320f, 286f)
                lineTo(320f, 628f)
                lineTo(480f, 548f)
                lineTo(570f, 593f)
                quadTo(559f, 614f, 553.5f, 637.5f)
                quadTo(548f, 661f, 548f, 687f)
                quadTo(548f, 731f, 564.5f, 770.5f)
                quadTo(581f, 810f, 612f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(732f, 837f)
                lineTo(732f, 717f)
                lineTo(612f, 717f)
                lineTo(612f, 657f)
                lineTo(732f, 657f)
                lineTo(732f, 537f)
                lineTo(792f, 537f)
                lineTo(792f, 657f)
                lineTo(912f, 657f)
                lineTo(912f, 717f)
                lineTo(792f, 717f)
                lineTo(792f, 837f)
                lineTo(732f, 837f)
                close()
                moveTo(197f, 226f)
                lineTo(762f, 226f)
                lineTo(725.59f, 180f)
                lineTo(233f, 180f)
                lineTo(197f, 226f)
                close()
            }
        }.build()
        return _BoxAdd!!
    }

@Suppress("ObjectPropertyName")
private var _BoxAdd: ImageVector? = null
