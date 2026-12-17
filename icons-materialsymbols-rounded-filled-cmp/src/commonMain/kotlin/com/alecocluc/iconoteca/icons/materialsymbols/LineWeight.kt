package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LineWeight: ImageVector
    get() {
        if (_LineWeight != null) {
            return _LineWeight!!
        }
        _LineWeight = ImageVector.Builder(
            name = "LineWeight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(135f, 800f)
                quadTo(129f, 800f, 124.5f, 795.5f)
                quadTo(120f, 791f, 120f, 785f)
                quadTo(120f, 779f, 124.5f, 774.5f)
                quadTo(129f, 770f, 135f, 770f)
                lineTo(825f, 770f)
                quadTo(831f, 770f, 835.5f, 774.5f)
                quadTo(840f, 779f, 840f, 785f)
                quadTo(840f, 791f, 835.5f, 795.5f)
                quadTo(831f, 800f, 825f, 800f)
                lineTo(135f, 800f)
                close()
                moveTo(150f, 710f)
                quadTo(137.25f, 710f, 128.63f, 701.32f)
                quadTo(120f, 692.65f, 120f, 679.82f)
                quadTo(120f, 667f, 128.63f, 658.5f)
                quadTo(137.25f, 650f, 150f, 650f)
                lineTo(810f, 650f)
                quadTo(822.75f, 650f, 831.38f, 658.68f)
                quadTo(840f, 667.35f, 840f, 680.18f)
                quadTo(840f, 693f, 831.38f, 701.5f)
                quadTo(822.75f, 710f, 810f, 710f)
                lineTo(150f, 710f)
                close()
                moveTo(150f, 590f)
                quadTo(137.25f, 590f, 128.63f, 581.35f)
                quadTo(120f, 572.69f, 120f, 559.9f)
                lineTo(120f, 529.79f)
                quadTo(120f, 517f, 128.63f, 508.5f)
                quadTo(137.25f, 500f, 150f, 500f)
                lineTo(810f, 500f)
                quadTo(822.75f, 500f, 831.38f, 508.65f)
                quadTo(840f, 517.31f, 840f, 530.1f)
                lineTo(840f, 560.21f)
                quadTo(840f, 573f, 831.38f, 581.5f)
                quadTo(822.75f, 590f, 810f, 590f)
                lineTo(150f, 590f)
                close()
                moveTo(150f, 440f)
                quadTo(137.25f, 440f, 128.63f, 431.37f)
                quadTo(120f, 422.75f, 120f, 410f)
                lineTo(120f, 190f)
                quadTo(120f, 177.25f, 128.63f, 168.62f)
                quadTo(137.25f, 160f, 150f, 160f)
                lineTo(810f, 160f)
                quadTo(822.75f, 160f, 831.38f, 168.62f)
                quadTo(840f, 177.25f, 840f, 190f)
                lineTo(840f, 410f)
                quadTo(840f, 422.75f, 831.38f, 431.37f)
                quadTo(822.75f, 440f, 810f, 440f)
                lineTo(150f, 440f)
                close()
            }
        }.build()
        return _LineWeight!!
    }

@Suppress("ObjectPropertyName")
private var _LineWeight: ImageVector? = null
