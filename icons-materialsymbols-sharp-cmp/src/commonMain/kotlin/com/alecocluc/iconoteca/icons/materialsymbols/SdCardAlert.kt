package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SdCardAlert: ImageVector
    get() {
        if (_SdCardAlert != null) {
            return _SdCardAlert!!
        }
        _SdCardAlert = ImageVector.Builder(
            name = "SdCardAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(445f, 671f)
                lineTo(515f, 671f)
                lineTo(515f, 601f)
                lineTo(445f, 601f)
                lineTo(445f, 671f)
                close()
                moveTo(452f, 528f)
                lineTo(512f, 528f)
                lineTo(512f, 323f)
                lineTo(452f, 323f)
                lineTo(452f, 528f)
                close()
                moveTo(800f, 880f)
                lineTo(160f, 880f)
                lineTo(160f, 319f)
                lineTo(399f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                close()
                moveTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(426f, 140f)
                lineTo(220f, 346.12f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                close()
                moveTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(740f, 820f)
                close()
            }
        }.build()
        return _SdCardAlert!!
    }

@Suppress("ObjectPropertyName")
private var _SdCardAlert: ImageVector? = null
