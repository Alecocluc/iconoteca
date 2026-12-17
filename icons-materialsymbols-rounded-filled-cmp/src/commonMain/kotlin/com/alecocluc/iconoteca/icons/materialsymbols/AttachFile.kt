package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AttachFile: ImageVector
    get() {
        if (_AttachFile != null) {
            return _AttachFile!!
        }
        _AttachFile = ImageVector.Builder(
            name = "AttachFile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(728f, 634f)
                quadTo(728f, 737f, 655.82f, 808.5f)
                quadTo(583.65f, 880f, 480.82f, 880f)
                quadTo(378f, 880f, 305.5f, 808.5f)
                quadTo(233f, 737f, 233f, 634f)
                lineTo(233f, 254f)
                quadTo(233f, 181.5f, 284.5f, 130.75f)
                quadTo(336f, 80f, 408f, 80f)
                quadTo(480f, 80f, 531.5f, 130.75f)
                quadTo(583f, 181.5f, 583f, 254f)
                lineTo(583f, 614f)
                quadTo(583f, 656f, 553f, 686f)
                quadTo(523f, 716f, 480.5f, 716f)
                quadTo(438f, 716f, 408f, 686.33f)
                quadTo(378f, 656.65f, 378f, 614f)
                lineTo(378f, 274f)
                quadTo(378f, 261.25f, 386.68f, 252.62f)
                quadTo(395.35f, 244f, 408.18f, 244f)
                quadTo(421f, 244f, 429.5f, 252.62f)
                quadTo(438f, 261.25f, 438f, 274f)
                lineTo(438f, 614f)
                quadTo(438f, 631f, 450.5f, 643.5f)
                quadTo(463f, 656f, 481.14f, 656f)
                quadTo(499.28f, 656f, 511.14f, 643.5f)
                quadTo(523f, 631f, 523f, 614f)
                lineTo(523f, 254f)
                quadTo(523f, 206f, 489.5f, 173f)
                quadTo(456f, 140f, 407.79f, 140f)
                quadTo(359.58f, 140f, 326.29f, 173.06f)
                quadTo(293f, 206.12f, 293f, 254f)
                lineTo(293f, 634f)
                quadTo(293f, 712f, 347.97f, 766f)
                quadTo(402.94f, 820f, 481f, 820f)
                quadTo(558.92f, 820f, 613.46f, 766f)
                quadTo(668f, 712f, 668f, 634f)
                lineTo(668f, 274f)
                quadTo(668f, 261.25f, 676.68f, 252.62f)
                quadTo(685.35f, 244f, 698.18f, 244f)
                quadTo(711f, 244f, 719.5f, 252.62f)
                quadTo(728f, 261.25f, 728f, 274f)
                lineTo(728f, 634f)
                close()
            }
        }.build()
        return _AttachFile!!
    }

@Suppress("ObjectPropertyName")
private var _AttachFile: ImageVector? = null
