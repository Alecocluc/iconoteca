package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ThumbDown: ImageVector
    get() {
        if (_ThumbDown != null) {
            return _ThumbDown!!
        }
        _ThumbDown = ImageVector.Builder(
            name = "ThumbDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(105f, 632f)
                quadTo(81f, 632f, 63f, 614f)
                quadTo(45f, 596f, 45f, 572f)
                lineTo(45f, 490.16f)
                quadTo(45f, 483f, 43.5f, 475.5f)
                quadTo(42f, 468f, 45f, 461f)
                lineTo(171f, 171f)
                quadTo(179.88f, 149.75f, 200.59f, 134.87f)
                quadTo(221.31f, 120f, 244f, 120f)
                lineTo(688f, 120f)
                lineTo(688f, 632f)
                lineTo(463f, 870f)
                quadTo(449.4f, 884f, 430.81f, 886.5f)
                quadTo(412.23f, 889f, 395f, 879f)
                quadTo(378f, 869f, 369.5f, 851.5f)
                quadTo(361f, 834f, 365.3f, 815f)
                lineTo(404f, 632f)
                lineTo(105f, 632f)
                close()
                moveTo(628f, 607f)
                lineTo(628f, 180f)
                lineTo(231f, 180f)
                lineTo(105f, 479f)
                lineTo(105f, 572f)
                lineTo(478f, 572f)
                lineTo(425f, 821f)
                lineTo(628f, 607f)
                close()
                moveTo(821f, 120f)
                quadTo(845.75f, 120f, 863.38f, 137.62f)
                quadTo(881f, 155.25f, 881f, 180f)
                lineTo(881f, 572f)
                quadTo(881f, 596.75f, 863.38f, 614.37f)
                quadTo(845.75f, 632f, 821f, 632f)
                lineTo(688f, 632f)
                lineTo(688f, 572f)
                lineTo(821f, 572f)
                lineTo(821f, 180f)
                lineTo(688f, 180f)
                lineTo(688f, 120f)
                lineTo(821f, 120f)
                close()
                moveTo(628f, 180f)
                lineTo(628f, 607f)
                lineTo(628f, 180f)
                close()
            }
        }.build()
        return _ThumbDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDown: ImageVector? = null
