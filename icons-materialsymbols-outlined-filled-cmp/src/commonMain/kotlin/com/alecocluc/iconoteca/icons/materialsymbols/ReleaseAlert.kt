package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ReleaseAlert: ImageVector
    get() {
        if (_ReleaseAlert != null) {
            return _ReleaseAlert!!
        }
        _ReleaseAlert = ImageVector.Builder(
            name = "ReleaseAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(346f, 900f)
                lineTo(270f, 770f)
                lineTo(119f, 739f)
                lineTo(136f, 592f)
                lineTo(40f, 480f)
                lineTo(136f, 369f)
                lineTo(119f, 222f)
                lineTo(270f, 191f)
                lineTo(346f, 60f)
                lineTo(480f, 122f)
                lineTo(614f, 60f)
                lineTo(691f, 191f)
                lineTo(841f, 222f)
                lineTo(824f, 369f)
                lineTo(920f, 480f)
                lineTo(824f, 592f)
                lineTo(841f, 739f)
                lineTo(691f, 770f)
                lineTo(614f, 900f)
                lineTo(480f, 838f)
                lineTo(346f, 900f)
                close()
                moveTo(503.5f, 670.5f)
                quadTo(513f, 661f, 513f, 647f)
                quadTo(513f, 633f, 503.5f, 623.5f)
                quadTo(494f, 614f, 480f, 614f)
                quadTo(466f, 614f, 456.5f, 623.5f)
                quadTo(447f, 633f, 447f, 647f)
                quadTo(447f, 661f, 456.5f, 670.5f)
                quadTo(466f, 680f, 480f, 680f)
                quadTo(494f, 680f, 503.5f, 670.5f)
                close()
                moveTo(453f, 527f)
                lineTo(513f, 527f)
                lineTo(513f, 274f)
                lineTo(453f, 274f)
                lineTo(453f, 527f)
                close()
            }
        }.build()
        return _ReleaseAlert!!
    }

@Suppress("ObjectPropertyName")
private var _ReleaseAlert: ImageVector? = null
