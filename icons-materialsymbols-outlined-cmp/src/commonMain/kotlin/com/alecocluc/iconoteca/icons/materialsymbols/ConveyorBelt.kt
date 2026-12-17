package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ConveyorBelt: ImageVector
    get() {
        if (_ConveyorBelt != null) {
            return _ConveyorBelt!!
        }
        _ConveyorBelt = ImageVector.Builder(
            name = "ConveyorBelt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201f, 840f)
                quadTo(151f, 840f, 116f, 805f)
                quadTo(81f, 770f, 81f, 720f)
                quadTo(81f, 670f, 116f, 635f)
                quadTo(151f, 600f, 201f, 600f)
                lineTo(761f, 600f)
                quadTo(811f, 600f, 846f, 635f)
                quadTo(881f, 670f, 881f, 720f)
                quadTo(881f, 770f, 846f, 805f)
                quadTo(811f, 840f, 761f, 840f)
                lineTo(201f, 840f)
                close()
                moveTo(201f, 780f)
                lineTo(761f, 780f)
                quadTo(786.5f, 780f, 803.75f, 762.5f)
                quadTo(821f, 745f, 821f, 720f)
                quadTo(821f, 695f, 803.75f, 677.5f)
                quadTo(786.5f, 660f, 761f, 660f)
                lineTo(201f, 660f)
                quadTo(175.5f, 660f, 158.25f, 677.5f)
                quadTo(141f, 695f, 141f, 720f)
                quadTo(141f, 745f, 158.25f, 762.5f)
                quadTo(175.5f, 780f, 201f, 780f)
                close()
                moveTo(391f, 520f)
                quadTo(378.25f, 520f, 369.63f, 511.37f)
                quadTo(361f, 502.75f, 361f, 490f)
                lineTo(361f, 150f)
                quadTo(361f, 137.25f, 369.63f, 128.62f)
                quadTo(378.25f, 120f, 391f, 120f)
                lineTo(731f, 120f)
                quadTo(743.75f, 120f, 752.38f, 128.62f)
                quadTo(761f, 137.25f, 761f, 150f)
                lineTo(761f, 490f)
                quadTo(761f, 502.75f, 752.38f, 511.37f)
                quadTo(743.75f, 520f, 731f, 520f)
                lineTo(391f, 520f)
                close()
                moveTo(421f, 460f)
                lineTo(701f, 460f)
                lineTo(701f, 180f)
                lineTo(421f, 180f)
                lineTo(421f, 460f)
                close()
                moveTo(79f, 430f)
                lineTo(79f, 370f)
                lineTo(300f, 370f)
                lineTo(300f, 430f)
                lineTo(79f, 430f)
                close()
                moveTo(480f, 310f)
                lineTo(642f, 310f)
                lineTo(642f, 250f)
                lineTo(480f, 250f)
                lineTo(480f, 310f)
                close()
                moveTo(161f, 310f)
                lineTo(308f, 310f)
                lineTo(308f, 250f)
                lineTo(161f, 250f)
                lineTo(161f, 310f)
                close()
                moveTo(421f, 460f)
                lineTo(421f, 180f)
                lineTo(421f, 460f)
                close()
            }
        }.build()
        return _ConveyorBelt!!
    }

@Suppress("ObjectPropertyName")
private var _ConveyorBelt: ImageVector? = null
