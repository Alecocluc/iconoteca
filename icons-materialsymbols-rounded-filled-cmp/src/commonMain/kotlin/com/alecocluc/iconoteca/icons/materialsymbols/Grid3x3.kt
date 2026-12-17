package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Grid3x3: ImageVector
    get() {
        if (_Grid3x3 != null) {
            return _Grid3x3!!
        }
        _Grid3x3 = ImageVector.Builder(
            name = "Grid3x3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(333f, 627f)
                lineTo(190f, 627f)
                quadTo(177.25f, 627f, 168.63f, 618.32f)
                quadTo(160f, 609.65f, 160f, 596.82f)
                quadTo(160f, 584f, 168.63f, 575.5f)
                quadTo(177.25f, 567f, 190f, 567f)
                lineTo(333f, 567f)
                lineTo(333f, 393f)
                lineTo(190f, 393f)
                quadTo(177.25f, 393f, 168.63f, 384.32f)
                quadTo(160f, 375.65f, 160f, 362.82f)
                quadTo(160f, 350f, 168.63f, 341.5f)
                quadTo(177.25f, 333f, 190f, 333f)
                lineTo(333f, 333f)
                lineTo(333f, 190f)
                quadTo(333f, 177.25f, 341.68f, 168.62f)
                quadTo(350.35f, 160f, 363.18f, 160f)
                quadTo(376f, 160f, 384.5f, 168.62f)
                quadTo(393f, 177.25f, 393f, 190f)
                lineTo(393f, 333f)
                lineTo(567f, 333f)
                lineTo(567f, 190f)
                quadTo(567f, 177.25f, 575.68f, 168.62f)
                quadTo(584.35f, 160f, 597.18f, 160f)
                quadTo(610f, 160f, 618.5f, 168.62f)
                quadTo(627f, 177.25f, 627f, 190f)
                lineTo(627f, 333f)
                lineTo(770f, 333f)
                quadTo(782.75f, 333f, 791.38f, 341.68f)
                quadTo(800f, 350.35f, 800f, 363.18f)
                quadTo(800f, 376f, 791.38f, 384.5f)
                quadTo(782.75f, 393f, 770f, 393f)
                lineTo(627f, 393f)
                lineTo(627f, 567f)
                lineTo(770f, 567f)
                quadTo(782.75f, 567f, 791.38f, 575.68f)
                quadTo(800f, 584.35f, 800f, 597.18f)
                quadTo(800f, 610f, 791.38f, 618.5f)
                quadTo(782.75f, 627f, 770f, 627f)
                lineTo(627f, 627f)
                lineTo(627f, 770f)
                quadTo(627f, 782.75f, 618.32f, 791.37f)
                quadTo(609.65f, 800f, 596.82f, 800f)
                quadTo(584f, 800f, 575.5f, 791.37f)
                quadTo(567f, 782.75f, 567f, 770f)
                lineTo(567f, 627f)
                lineTo(393f, 627f)
                lineTo(393f, 770f)
                quadTo(393f, 782.75f, 384.32f, 791.37f)
                quadTo(375.65f, 800f, 362.82f, 800f)
                quadTo(350f, 800f, 341.5f, 791.37f)
                quadTo(333f, 782.75f, 333f, 770f)
                lineTo(333f, 627f)
                close()
                moveTo(393f, 567f)
                lineTo(567f, 567f)
                lineTo(567f, 393f)
                lineTo(393f, 393f)
                lineTo(393f, 567f)
                close()
            }
        }.build()
        return _Grid3x3!!
    }

@Suppress("ObjectPropertyName")
private var _Grid3x3: ImageVector? = null
