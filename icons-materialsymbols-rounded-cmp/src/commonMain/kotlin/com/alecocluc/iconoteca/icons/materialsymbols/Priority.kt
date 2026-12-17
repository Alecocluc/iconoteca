package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Priority: ImageVector
    get() {
        if (_Priority != null) {
            return _Priority!!
        }
        _Priority = ImageVector.Builder(
            name = "Priority",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(351f, 840f)
                quadTo(254f, 840f, 187f, 773f)
                quadTo(120f, 706f, 120f, 609f)
                lineTo(120f, 351f)
                quadTo(120f, 254f, 187f, 187f)
                quadTo(254f, 120f, 351f, 120f)
                lineTo(609f, 120f)
                quadTo(706f, 120f, 773f, 187f)
                quadTo(840f, 254f, 840f, 351f)
                lineTo(840f, 609f)
                quadTo(840f, 706f, 773f, 773f)
                quadTo(706f, 840f, 609f, 840f)
                lineTo(351f, 840f)
                close()
                moveTo(439f, 549f)
                lineTo(363f, 473f)
                quadTo(354f, 464f, 341.5f, 464.5f)
                quadTo(329f, 465f, 320f, 474f)
                quadTo(311f, 483f, 311f, 495.5f)
                quadTo(311f, 508f, 320f, 517f)
                lineTo(418f, 614f)
                quadTo(427f, 623f, 439f, 623f)
                quadTo(451f, 623f, 460f, 614f)
                lineTo(658f, 416f)
                quadTo(667f, 407f, 667f, 394.5f)
                quadTo(667f, 382f, 658f, 373f)
                quadTo(649f, 364f, 636.5f, 364f)
                quadTo(624f, 364f, 615f, 373f)
                lineTo(439f, 549f)
                close()
                moveTo(351f, 780f)
                lineTo(609f, 780f)
                quadTo(680f, 780f, 730f, 730f)
                quadTo(780f, 680f, 780f, 609f)
                lineTo(780f, 351f)
                quadTo(780f, 280f, 730f, 230f)
                quadTo(680f, 180f, 609f, 180f)
                lineTo(351f, 180f)
                quadTo(280f, 180f, 230f, 230f)
                quadTo(180f, 280f, 180f, 351f)
                lineTo(180f, 609f)
                quadTo(180f, 680f, 230f, 730f)
                quadTo(280f, 780f, 351f, 780f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Priority!!
    }

@Suppress("ObjectPropertyName")
private var _Priority: ImageVector? = null
