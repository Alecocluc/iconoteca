package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FullscreenExit: ImageVector
    get() {
        if (_FullscreenExit != null) {
            return _FullscreenExit!!
        }
        _FullscreenExit = ImageVector.Builder(
            name = "FullscreenExit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253f, 707f)
                lineTo(150f, 707f)
                quadTo(137.25f, 707f, 128.63f, 698.32f)
                quadTo(120f, 689.65f, 120f, 676.82f)
                quadTo(120f, 664f, 128.63f, 655.5f)
                quadTo(137.25f, 647f, 150f, 647f)
                lineTo(283f, 647f)
                quadTo(295.75f, 647f, 304.38f, 655.62f)
                quadTo(313f, 664.25f, 313f, 677f)
                lineTo(313f, 810f)
                quadTo(313f, 822.75f, 304.32f, 831.37f)
                quadTo(295.65f, 840f, 282.82f, 840f)
                quadTo(270f, 840f, 261.5f, 831.37f)
                quadTo(253f, 822.75f, 253f, 810f)
                lineTo(253f, 707f)
                close()
                moveTo(707f, 707f)
                lineTo(707f, 810f)
                quadTo(707f, 822.75f, 698.32f, 831.37f)
                quadTo(689.65f, 840f, 676.82f, 840f)
                quadTo(664f, 840f, 655.5f, 831.37f)
                quadTo(647f, 822.75f, 647f, 810f)
                lineTo(647f, 677f)
                quadTo(647f, 664.25f, 655.63f, 655.62f)
                quadTo(664.25f, 647f, 677f, 647f)
                lineTo(810f, 647f)
                quadTo(822.75f, 647f, 831.38f, 655.68f)
                quadTo(840f, 664.35f, 840f, 677.18f)
                quadTo(840f, 690f, 831.38f, 698.5f)
                quadTo(822.75f, 707f, 810f, 707f)
                lineTo(707f, 707f)
                close()
                moveTo(253f, 253f)
                lineTo(253f, 150f)
                quadTo(253f, 137.25f, 261.68f, 128.62f)
                quadTo(270.35f, 120f, 283.18f, 120f)
                quadTo(296f, 120f, 304.5f, 128.62f)
                quadTo(313f, 137.25f, 313f, 150f)
                lineTo(313f, 283f)
                quadTo(313f, 295.75f, 304.38f, 304.37f)
                quadTo(295.75f, 313f, 283f, 313f)
                lineTo(150f, 313f)
                quadTo(137.25f, 313f, 128.63f, 304.32f)
                quadTo(120f, 295.65f, 120f, 282.82f)
                quadTo(120f, 270f, 128.63f, 261.5f)
                quadTo(137.25f, 253f, 150f, 253f)
                lineTo(253f, 253f)
                close()
                moveTo(707f, 253f)
                lineTo(810f, 253f)
                quadTo(822.75f, 253f, 831.38f, 261.68f)
                quadTo(840f, 270.35f, 840f, 283.18f)
                quadTo(840f, 296f, 831.38f, 304.5f)
                quadTo(822.75f, 313f, 810f, 313f)
                lineTo(677f, 313f)
                quadTo(664.25f, 313f, 655.63f, 304.37f)
                quadTo(647f, 295.75f, 647f, 283f)
                lineTo(647f, 150f)
                quadTo(647f, 137.25f, 655.68f, 128.62f)
                quadTo(664.35f, 120f, 677.18f, 120f)
                quadTo(690f, 120f, 698.5f, 128.62f)
                quadTo(707f, 137.25f, 707f, 150f)
                lineTo(707f, 253f)
                close()
            }
        }.build()
        return _FullscreenExit!!
    }

@Suppress("ObjectPropertyName")
private var _FullscreenExit: ImageVector? = null
