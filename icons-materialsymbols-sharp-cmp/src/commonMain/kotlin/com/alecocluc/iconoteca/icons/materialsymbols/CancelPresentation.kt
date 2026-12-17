package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CancelPresentation: ImageVector
    get() {
        if (_CancelPresentation != null) {
            return _CancelPresentation!!
        }
        _CancelPresentation = ImageVector.Builder(
            name = "CancelPresentation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(358f, 644f)
                lineTo(480f, 522f)
                lineTo(602f, 644f)
                lineTo(644f, 602f)
                lineTo(522f, 480f)
                lineTo(644f, 358f)
                lineTo(602f, 316f)
                lineTo(480f, 438f)
                lineTo(358f, 316f)
                lineTo(316f, 358f)
                lineTo(438f, 480f)
                lineTo(316f, 602f)
                lineTo(358f, 644f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _CancelPresentation!!
    }

@Suppress("ObjectPropertyName")
private var _CancelPresentation: ImageVector? = null
