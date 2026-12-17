package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddModerator: ImageVector
    get() {
        if (_AddModerator != null) {
            return _AddModerator!!
        }
        _AddModerator = ImageVector.Builder(
            name = "AddModerator",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(342f, 848f, 251f, 723.5f)
                quadTo(160f, 599f, 160f, 438f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 469f)
                quadTo(786f, 462f, 770f, 456.5f)
                quadTo(754f, 451f, 740f, 449f)
                lineTo(740f, 241f)
                lineTo(480f, 145f)
                lineTo(220f, 241f)
                lineTo(220f, 438f)
                quadTo(220f, 514f, 244.5f, 578f)
                quadTo(269f, 642f, 307f, 690.5f)
                quadTo(345f, 739f, 391f, 771f)
                quadTo(437f, 803f, 480f, 817f)
                quadTo(486f, 829f, 498f, 844f)
                quadTo(510f, 859f, 518f, 867f)
                quadTo(509f, 872f, 499f, 874.5f)
                quadTo(489f, 877f, 480f, 880f)
                close()
                moveTo(692.5f, 880f)
                quadTo(615f, 880f, 560f, 824.5f)
                quadTo(505f, 769f, 505f, 693f)
                quadTo(505f, 614.57f, 559.99f, 559.28f)
                quadTo(614.98f, 504f, 693f, 504f)
                quadTo(770f, 504f, 825.5f, 559.28f)
                quadTo(881f, 614.57f, 881f, 693f)
                quadTo(881f, 769f, 825.5f, 824.5f)
                quadTo(770f, 880f, 692.5f, 880f)
                close()
                moveTo(480f, 481f)
                close()
                moveTo(678f, 800f)
                lineTo(711f, 800f)
                lineTo(711f, 710f)
                lineTo(801f, 710f)
                lineTo(801f, 677f)
                lineTo(711f, 677f)
                lineTo(711f, 587f)
                lineTo(678f, 587f)
                lineTo(678f, 677f)
                lineTo(588f, 677f)
                lineTo(588f, 710f)
                lineTo(678f, 710f)
                lineTo(678f, 800f)
                close()
            }
        }.build()
        return _AddModerator!!
    }

@Suppress("ObjectPropertyName")
private var _AddModerator: ImageVector? = null
