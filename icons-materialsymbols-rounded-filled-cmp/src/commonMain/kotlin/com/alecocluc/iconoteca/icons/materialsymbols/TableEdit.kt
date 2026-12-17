package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TableEdit: ImageVector
    get() {
        if (_TableEdit != null) {
            return _TableEdit!!
        }
        _TableEdit = ImageVector.Builder(
            name = "TableEdit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 560f)
                lineTo(120f, 340f)
                lineTo(450f, 340f)
                lineTo(450f, 560f)
                lineTo(120f, 560f)
                close()
                moveTo(120f, 280f)
                lineTo(120f, 180f)
                quadTo(120f, 155f, 137.5f, 137.5f)
                quadTo(155f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(805f, 120f, 822.5f, 137.5f)
                quadTo(840f, 155f, 840f, 180f)
                lineTo(840f, 280f)
                lineTo(120f, 280f)
                close()
                moveTo(550f, 880f)
                quadTo(537f, 880f, 528.5f, 871.5f)
                quadTo(520f, 863f, 520f, 850f)
                lineTo(520f, 782f)
                quadTo(520f, 770f, 525f, 758.5f)
                quadTo(530f, 747f, 538f, 739f)
                lineTo(741f, 537f)
                quadTo(750f, 528f, 761f, 524f)
                quadTo(772f, 520f, 783f, 520f)
                quadTo(795f, 520f, 806f, 524.5f)
                quadTo(817f, 529f, 826f, 538f)
                lineTo(863f, 575f)
                quadTo(872f, 584f, 876f, 595f)
                quadTo(880f, 606f, 880f, 617f)
                quadTo(880f, 628f, 875.5f, 639.5f)
                quadTo(871f, 651f, 862f, 660f)
                lineTo(661f, 862f)
                quadTo(653f, 870f, 641.5f, 875f)
                quadTo(630f, 880f, 618f, 880f)
                lineTo(550f, 880f)
                close()
                moveTo(783f, 656f)
                lineTo(820f, 617f)
                lineTo(783f, 580f)
                lineTo(745f, 618f)
                lineTo(783f, 656f)
                close()
                moveTo(180f, 840f)
                quadTo(155f, 840f, 137.5f, 822.5f)
                quadTo(120f, 805f, 120f, 780f)
                lineTo(120f, 620f)
                lineTo(450f, 620f)
                lineTo(450f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(510f, 560f)
                lineTo(510f, 340f)
                lineTo(840f, 340f)
                lineTo(840f, 459f)
                quadTo(807f, 440f, 768.5f, 444.5f)
                quadTo(730f, 449f, 702f, 477f)
                lineTo(619f, 560f)
                lineTo(510f, 560f)
                close()
            }
        }.build()
        return _TableEdit!!
    }

@Suppress("ObjectPropertyName")
private var _TableEdit: ImageVector? = null
