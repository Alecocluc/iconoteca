package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MotionSensorActive: ImageVector
    get() {
        if (_MotionSensorActive != null) {
            return _MotionSensorActive!!
        }
        _MotionSensorActive = ImageVector.Builder(
            name = "MotionSensorActive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 648f)
                lineTo(140f, 648f)
                lineTo(140f, 820f)
                lineTo(312f, 820f)
                lineTo(312f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(80f, 312f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(312f, 80f)
                lineTo(312f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 312f)
                lineTo(80f, 312f)
                close()
                moveTo(450f, 757f)
                quadTo(352f, 746f, 283f, 677f)
                quadTo(214f, 608f, 203f, 510f)
                lineTo(262f, 510f)
                quadTo(272f, 584f, 324.5f, 636f)
                quadTo(377f, 688f, 450f, 698f)
                lineTo(450f, 757f)
                close()
                moveTo(203f, 450f)
                quadTo(214f, 352f, 283f, 283f)
                quadTo(352f, 214f, 450f, 203f)
                lineTo(450f, 262f)
                quadTo(376f, 272f, 324f, 324f)
                quadTo(272f, 376f, 262f, 450f)
                lineTo(203f, 450f)
                close()
                moveTo(480f, 550f)
                quadTo(451f, 550f, 430.5f, 529.5f)
                quadTo(410f, 509f, 410f, 480f)
                quadTo(410f, 451f, 430.5f, 430.5f)
                quadTo(451f, 410f, 480f, 410f)
                quadTo(509f, 410f, 529.5f, 430.5f)
                quadTo(550f, 451f, 550f, 480f)
                quadTo(550f, 509f, 529.5f, 529.5f)
                quadTo(509f, 550f, 480f, 550f)
                close()
                moveTo(510f, 757f)
                lineTo(510f, 698f)
                quadTo(584f, 688f, 636f, 635.5f)
                quadTo(688f, 583f, 698f, 510f)
                lineTo(757f, 510f)
                quadTo(746f, 608f, 677f, 677f)
                quadTo(608f, 746f, 510f, 757f)
                close()
                moveTo(698f, 450f)
                quadTo(688f, 376f, 636f, 324f)
                quadTo(584f, 272f, 510f, 262f)
                lineTo(510f, 203f)
                quadTo(608f, 214f, 677f, 283f)
                quadTo(746f, 352f, 757f, 450f)
                lineTo(698f, 450f)
                close()
                moveTo(648f, 880f)
                lineTo(648f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 648f)
                lineTo(880f, 648f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(648f, 880f)
                close()
                moveTo(820f, 312f)
                lineTo(820f, 140f)
                lineTo(648f, 140f)
                lineTo(648f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 312f)
                lineTo(820f, 312f)
                close()
            }
        }.build()
        return _MotionSensorActive!!
    }

@Suppress("ObjectPropertyName")
private var _MotionSensorActive: ImageVector? = null
