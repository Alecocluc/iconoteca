package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TableChartView: ImageVector
    get() {
        if (_TableChartView != null) {
            return _TableChartView!!
        }
        _TableChartView = ImageVector.Builder(
            name = "TableChartView",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(268f, 852f)
                quadTo(259f, 843f, 259f, 831f)
                quadTo(259f, 819f, 268f, 810f)
                lineTo(474f, 604f)
                quadTo(491f, 586f, 516.5f, 586.5f)
                quadTo(542f, 587f, 559f, 604f)
                lineTo(656f, 701f)
                lineTo(851f, 507f)
                quadTo(860f, 498f, 872f, 498f)
                quadTo(884f, 498f, 893f, 506.84f)
                quadTo(902f, 515.68f, 902f, 527.84f)
                quadTo(902f, 540f, 893f, 549f)
                lineTo(698f, 744f)
                quadTo(680.88f, 761f, 655.94f, 761f)
                quadTo(631f, 761f, 614f, 744f)
                lineTo(516f, 646f)
                lineTo(310f, 852f)
                quadTo(301f, 861f, 289f, 861f)
                quadTo(277f, 861f, 268f, 852f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 160f)
                quadTo(80f, 136f, 98f, 118f)
                quadTo(116f, 100f, 140f, 100f)
                lineTo(740f, 100f)
                quadTo(764f, 100f, 782f, 118f)
                quadTo(800f, 136f, 800f, 160f)
                lineTo(800f, 360f)
                quadTo(800f, 372.75f, 791.38f, 381.37f)
                quadTo(782.75f, 390f, 770f, 390f)
                lineTo(140f, 390f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 330f)
                lineTo(740f, 330f)
                lineTo(740f, 160f)
                lineTo(140f, 160f)
                lineTo(140f, 330f)
                close()
                moveTo(140f, 330f)
                lineTo(140f, 160f)
                lineTo(140f, 330f)
                close()
            }
        }.build()
        return _TableChartView!!
    }

@Suppress("ObjectPropertyName")
private var _TableChartView: ImageVector? = null
