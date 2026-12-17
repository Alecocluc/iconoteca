package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ResetIso: ImageVector
    get() {
        if (_ResetIso != null) {
            return _ResetIso!!
        }
        _ResetIso = ImageVector.Builder(
            name = "ResetIso",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 609f)
                lineTo(480f, 526f)
                quadTo(480f, 507f, 493f, 494f)
                quadTo(506f, 481f, 525f, 481f)
                lineTo(607f, 482f)
                lineTo(480f, 609f)
                close()
                moveTo(480f, 770f)
                lineTo(480f, 685f)
                lineTo(684f, 482f)
                lineTo(768f, 482f)
                lineTo(480f, 770f)
                close()
                moveTo(484f, 836f)
                lineTo(836f, 484f)
                quadTo(851f, 489f, 862f, 500.5f)
                quadTo(873f, 512f, 878f, 527f)
                lineTo(527f, 879f)
                quadTo(511f, 874f, 500f, 863f)
                quadTo(489f, 852f, 484f, 836f)
                close()
                moveTo(606f, 880f)
                lineTo(880f, 606f)
                lineTo(880f, 691f)
                lineTo(691f, 880f)
                lineTo(606f, 880f)
                close()
                moveTo(768f, 880f)
                lineTo(880f, 768f)
                lineTo(880f, 835f)
                quadTo(880f, 854f, 867f, 867f)
                quadTo(854f, 880f, 835f, 880f)
                lineTo(768f, 880f)
                close()
                moveTo(835f, 420f)
                lineTo(773f, 420f)
                quadTo(750f, 318f, 669f, 249f)
                quadTo(588f, 180f, 480f, 180f)
                quadTo(355f, 180f, 267.5f, 267.5f)
                quadTo(180f, 355f, 180f, 480f)
                quadTo(180f, 561f, 218.5f, 627.5f)
                quadTo(257f, 694f, 320f, 734f)
                lineTo(320f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 840f)
                lineTo(160f, 840f)
                lineTo(160f, 780f)
                lineTo(281f, 780f)
                quadTo(208f, 732f, 164f, 653f)
                quadTo(120f, 574f, 120f, 480f)
                quadTo(120f, 405f, 148.5f, 339.5f)
                quadTo(177f, 274f, 225.5f, 225.5f)
                quadTo(274f, 177f, 339.5f, 148.5f)
                quadTo(405f, 120f, 480f, 120f)
                quadTo(614f, 120f, 713.5f, 206f)
                quadTo(813f, 292f, 835f, 420f)
                close()
            }
        }.build()
        return _ResetIso!!
    }

@Suppress("ObjectPropertyName")
private var _ResetIso: ImageVector? = null
