package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EditorChoice: ImageVector
    get() {
        if (_EditorChoice != null) {
            return _EditorChoice!!
        }
        _EditorChoice = ImageVector.Builder(
            name = "EditorChoice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 843f)
                lineTo(329f, 894f)
                quadTo(324f, 896f, 319.44f, 896.5f)
                quadTo(314.88f, 897f, 310.32f, 897f)
                quadTo(286f, 897f, 268f, 880.12f)
                quadTo(250f, 863.25f, 250f, 837f)
                lineTo(250f, 577f)
                lineTo(141f, 402f)
                quadTo(136f, 394f, 134.5f, 386.19f)
                quadTo(133f, 378.37f, 133f, 370.19f)
                quadTo(133f, 362f, 134.5f, 354f)
                quadTo(136f, 346f, 141f, 338f)
                lineTo(283f, 108f)
                quadTo(291f, 94f, 304.58f, 87f)
                quadTo(318.16f, 80f, 334f, 80f)
                lineTo(626f, 80f)
                quadTo(641.84f, 80f, 655.42f, 87f)
                quadTo(669f, 94f, 677f, 108f)
                lineTo(819f, 338f)
                quadTo(824f, 346f, 825.5f, 353.81f)
                quadTo(827f, 361.63f, 827f, 369.81f)
                quadTo(827f, 378f, 825.5f, 386f)
                quadTo(824f, 394f, 819f, 402f)
                lineTo(710f, 577f)
                lineTo(710f, 837f)
                quadTo(710f, 863.25f, 691.86f, 880.12f)
                quadTo(673.72f, 897f, 649.53f, 897f)
                quadTo(645f, 897f, 640.5f, 896.5f)
                quadTo(636f, 896f, 631f, 894f)
                lineTo(480f, 843f)
                close()
                moveTo(480f, 781f)
                lineTo(650f, 836f)
                lineTo(650f, 660f)
                lineTo(310f, 660f)
                lineTo(310f, 836f)
                lineTo(480f, 781f)
                close()
                moveTo(333.88f, 600f)
                lineTo(626f, 600f)
                lineTo(768f, 370f)
                lineTo(626.12f, 140f)
                lineTo(334f, 140f)
                lineTo(192f, 370f)
                lineTo(333.88f, 600f)
                close()
                moveTo(438f, 434f)
                lineTo(586f, 285f)
                quadTo(595f, 276f, 607f, 276f)
                quadTo(619f, 276f, 628f, 284.61f)
                quadTo(637f, 294f, 637.5f, 306.47f)
                quadTo(638f, 318.93f, 629f, 328f)
                lineTo(459f, 498f)
                quadTo(450f, 507f, 438f, 507f)
                quadTo(426f, 507f, 417f, 498f)
                lineTo(332f, 413f)
                quadTo(323f, 404f, 322.5f, 392f)
                quadTo(322f, 380f, 331f, 371f)
                quadTo(340f, 362f, 352.83f, 362f)
                quadTo(365.67f, 362f, 375f, 371f)
                lineTo(438f, 434f)
                close()
                moveTo(480f, 660f)
                lineTo(310f, 660f)
                lineTo(650f, 660f)
                lineTo(480f, 660f)
                close()
            }
        }.build()
        return _EditorChoice!!
    }

@Suppress("ObjectPropertyName")
private var _EditorChoice: ImageVector? = null
