package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.WebAssetOff: ImageVector
    get() {
        if (_WebAssetOff != null) {
            return _WebAssetOff!!
        }
        _WebAssetOff = ImageVector.Builder(
            name = "WebAssetOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(714f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(160f, 160f)
                lineTo(160f, 246f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(218f, 304f)
                lineTo(140f, 304f)
                lineTo(140f, 740f)
                close()
                moveTo(880f, 794f)
                lineTo(820f, 734f)
                lineTo(820f, 304f)
                lineTo(390f, 304f)
                lineTo(246f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 794f)
                close()
            }
        }.build()
        return _WebAssetOff!!
    }

@Suppress("ObjectPropertyName")
private var _WebAssetOff: ImageVector? = null
