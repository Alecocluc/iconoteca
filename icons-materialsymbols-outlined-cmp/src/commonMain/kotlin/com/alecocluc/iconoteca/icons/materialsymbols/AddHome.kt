package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddHome: ImageVector
    get() {
        if (_AddHome != null) {
            return _AddHome!!
        }
        _AddHome = ImageVector.Builder(
            name = "AddHome",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(718f, 780f)
                lineTo(751f, 780f)
                lineTo(751f, 670f)
                lineTo(861f, 670f)
                lineTo(861f, 637f)
                lineTo(751f, 637f)
                lineTo(751f, 527f)
                lineTo(718f, 527f)
                lineTo(718f, 637f)
                lineTo(608f, 637f)
                lineTo(608f, 670f)
                lineTo(718f, 670f)
                lineTo(718f, 780f)
                close()
                moveTo(732.5f, 840f)
                quadTo(655f, 840f, 600f, 784.5f)
                quadTo(545f, 729f, 545f, 653f)
                quadTo(545f, 574.57f, 599.99f, 519.28f)
                quadTo(654.98f, 464f, 733f, 464f)
                quadTo(810f, 464f, 865.5f, 519.28f)
                quadTo(921f, 574.57f, 921f, 653f)
                quadTo(921f, 729f, 865.5f, 784.5f)
                quadTo(810f, 840f, 732.5f, 840f)
                close()
                moveTo(160f, 760f)
                lineTo(160f, 280f)
                lineTo(480f, 40f)
                lineTo(800f, 280f)
                lineTo(800f, 414f)
                quadTo(786f, 409f, 771f, 407f)
                quadTo(756f, 405f, 740f, 404f)
                lineTo(740f, 310f)
                lineTo(480f, 115f)
                lineTo(220f, 310f)
                lineTo(220f, 700f)
                lineTo(490f, 700f)
                quadTo(492.6f, 715.84f, 497.8f, 730.92f)
                quadTo(503f, 746f, 510f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(480f, 407f)
                close()
            }
        }.build()
        return _AddHome!!
    }

@Suppress("ObjectPropertyName")
private var _AddHome: ImageVector? = null
