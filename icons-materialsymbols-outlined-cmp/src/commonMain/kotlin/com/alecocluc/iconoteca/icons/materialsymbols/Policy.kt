package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Policy: ImageVector
    get() {
        if (_Policy != null) {
            return _Policy!!
        }
        _Policy = ImageVector.Builder(
            name = "Policy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(340f, 845f, 250f, 717.5f)
                quadTo(160f, 590f, 160f, 438f)
                lineTo(160f, 200f)
                lineTo(480f, 80f)
                lineTo(800f, 200f)
                lineTo(800f, 438f)
                quadTo(800f, 516f, 778.5f, 592.5f)
                quadTo(757f, 669f, 703f, 735f)
                lineTo(563f, 601f)
                quadTo(544f, 612f, 522.84f, 619f)
                quadTo(501.68f, 626f, 480f, 626f)
                quadTo(418f, 626f, 374.5f, 583f)
                quadTo(331f, 540f, 331f, 477.5f)
                quadTo(331f, 415f, 374.5f, 371.5f)
                quadTo(418f, 328f, 480f, 328f)
                quadTo(542f, 328f, 585.5f, 371.5f)
                quadTo(629f, 415f, 629f, 478f)
                quadTo(629f, 499f, 623f, 520f)
                quadTo(617f, 541f, 604f, 558f)
                lineTo(692f, 642f)
                quadTo(716f, 599f, 728f, 545.5f)
                quadTo(740f, 492f, 740f, 438f)
                lineTo(740f, 239.52f)
                lineTo(480f, 145f)
                lineTo(220f, 239.52f)
                lineTo(220f, 438f)
                quadTo(220f, 569f, 292.5f, 674.5f)
                quadTo(365f, 780f, 480.2f, 818f)
                quadTo(509f, 810f, 550.5f, 785f)
                quadTo(592f, 760f, 616f, 737f)
                lineTo(658f, 780f)
                quadTo(623f, 812f, 574.5f, 840.5f)
                quadTo(526f, 869f, 480f, 880f)
                close()
                moveTo(543f, 540.5f)
                quadTo(569f, 515f, 569f, 477.5f)
                quadTo(569f, 440f, 542.8f, 414f)
                quadTo(516.59f, 388f, 479.8f, 388f)
                quadTo(443f, 388f, 417f, 414f)
                quadTo(391f, 440f, 391f, 477.5f)
                quadTo(391f, 515f, 417.2f, 540.5f)
                quadTo(443.41f, 566f, 480.2f, 566f)
                quadTo(517f, 566f, 543f, 540.5f)
                close()
                moveTo(479f, 476f)
                close()
            }
        }.build()
        return _Policy!!
    }

@Suppress("ObjectPropertyName")
private var _Policy: ImageVector? = null
