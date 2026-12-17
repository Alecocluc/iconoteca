package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Subject: ImageVector
    get() {
        if (_Subject != null) {
            return _Subject!!
        }
        _Subject = ImageVector.Builder(
            name = "Subject",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 760f)
                quadTo(177.25f, 760f, 168.63f, 751.32f)
                quadTo(160f, 742.65f, 160f, 729.82f)
                quadTo(160f, 717f, 168.63f, 708.5f)
                quadTo(177.25f, 700f, 190f, 700f)
                lineTo(516f, 700f)
                quadTo(528.75f, 700f, 537.38f, 708.68f)
                quadTo(546f, 717.35f, 546f, 730.18f)
                quadTo(546f, 743f, 537.38f, 751.5f)
                quadTo(528.75f, 760f, 516f, 760f)
                lineTo(190f, 760f)
                close()
                moveTo(190f, 593f)
                quadTo(177.25f, 593f, 168.63f, 584.32f)
                quadTo(160f, 575.65f, 160f, 562.82f)
                quadTo(160f, 550f, 168.63f, 541.5f)
                quadTo(177.25f, 533f, 190f, 533f)
                lineTo(770f, 533f)
                quadTo(782.75f, 533f, 791.38f, 541.68f)
                quadTo(800f, 550.35f, 800f, 563.18f)
                quadTo(800f, 576f, 791.38f, 584.5f)
                quadTo(782.75f, 593f, 770f, 593f)
                lineTo(190f, 593f)
                close()
                moveTo(190f, 427f)
                quadTo(177.25f, 427f, 168.63f, 418.32f)
                quadTo(160f, 409.65f, 160f, 396.82f)
                quadTo(160f, 384f, 168.63f, 375.5f)
                quadTo(177.25f, 367f, 190f, 367f)
                lineTo(770f, 367f)
                quadTo(782.75f, 367f, 791.38f, 375.68f)
                quadTo(800f, 384.35f, 800f, 397.18f)
                quadTo(800f, 410f, 791.38f, 418.5f)
                quadTo(782.75f, 427f, 770f, 427f)
                lineTo(190f, 427f)
                close()
                moveTo(190f, 260f)
                quadTo(177.25f, 260f, 168.63f, 251.32f)
                quadTo(160f, 242.65f, 160f, 229.82f)
                quadTo(160f, 217f, 168.63f, 208.5f)
                quadTo(177.25f, 200f, 190f, 200f)
                lineTo(770f, 200f)
                quadTo(782.75f, 200f, 791.38f, 208.68f)
                quadTo(800f, 217.35f, 800f, 230.18f)
                quadTo(800f, 243f, 791.38f, 251.5f)
                quadTo(782.75f, 260f, 770f, 260f)
                lineTo(190f, 260f)
                close()
            }
        }.build()
        return _Subject!!
    }

@Suppress("ObjectPropertyName")
private var _Subject: ImageVector? = null
