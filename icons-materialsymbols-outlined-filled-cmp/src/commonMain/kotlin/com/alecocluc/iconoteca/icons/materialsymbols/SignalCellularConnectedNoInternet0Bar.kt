package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SignalCellularConnectedNoInternet0Bar: ImageVector
    get() {
        if (_SignalCellularConnectedNoInternet0Bar != null) {
            return _SignalCellularConnectedNoInternet0Bar!!
        }
        _SignalCellularConnectedNoInternet0Bar = ImageVector.Builder(
            name = "SignalCellularConnectedNoInternet0Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(880f, 80f)
                lineTo(880f, 305f)
                lineTo(820f, 305f)
                lineTo(820f, 225f)
                lineTo(224f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(829f, 871f)
                quadTo(820f, 862f, 820f, 850f)
                quadTo(820f, 838f, 829f, 829f)
                quadTo(838f, 820f, 850f, 820f)
                quadTo(862f, 820f, 871f, 829f)
                quadTo(880f, 838f, 880f, 850f)
                quadTo(880f, 862f, 871f, 871f)
                quadTo(862f, 880f, 850f, 880f)
                quadTo(838f, 880f, 829f, 871f)
                close()
                moveTo(820f, 760f)
                lineTo(820f, 385f)
                lineTo(880f, 385f)
                lineTo(880f, 760f)
                lineTo(820f, 760f)
                close()
            }
        }.build()
        return _SignalCellularConnectedNoInternet0Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularConnectedNoInternet0Bar: ImageVector? = null
