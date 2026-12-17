package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PlayDisabled: ImageVector
    get() {
        if (_PlayDisabled != null) {
            return _PlayDisabled!!
        }
        _PlayDisabled = ImageVector.Builder(
            name = "PlayDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(635f, 564f)
                lineTo(592f, 521f)
                lineTo(661f, 477f)
                lineTo(332f, 268f)
                lineTo(332f, 197f)
                lineTo(772f, 477f)
                lineTo(635f, 564f)
                close()
                moveTo(793f, 891f)
                lineTo(532f, 630f)
                lineTo(332f, 757f)
                lineTo(332f, 430f)
                lineTo(70f, 167f)
                lineTo(112f, 125f)
                lineTo(836f, 849f)
                lineTo(793f, 891f)
                close()
                moveTo(392f, 495f)
                close()
                moveTo(392f, 648f)
                lineTo(485f, 589f)
                lineTo(392f, 495f)
                lineTo(392f, 648f)
                close()
                moveTo(332f, 268f)
                close()
            }
        }.build()
        return _PlayDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PlayDisabled: ImageVector? = null
