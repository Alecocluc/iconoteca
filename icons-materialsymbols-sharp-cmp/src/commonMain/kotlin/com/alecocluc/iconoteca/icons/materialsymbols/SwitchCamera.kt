package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SwitchCamera: ImageVector
    get() {
        if (_SwitchCamera != null) {
            return _SwitchCamera!!
        }
        _SwitchCamera = ImageVector.Builder(
            name = "SwitchCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 207f)
                lineTo(287f, 207f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(673f, 207f)
                lineTo(880f, 207f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 267f)
                lineTo(645f, 267f)
                lineTo(572f, 180f)
                lineTo(388f, 180f)
                lineTo(315f, 267f)
                lineTo(140f, 267f)
                lineTo(140f, 780f)
                close()
                moveTo(480f, 523f)
                close()
                moveTo(370f, 680f)
                lineTo(415f, 633f)
                lineTo(332f, 549f)
                lineTo(627f, 549f)
                lineTo(543f, 633f)
                lineTo(590f, 680f)
                lineTo(746f, 524f)
                lineTo(590f, 367f)
                lineTo(545f, 412f)
                lineTo(626f, 491f)
                lineTo(332f, 491f)
                lineTo(413f, 412f)
                lineTo(370f, 366f)
                lineTo(214f, 524f)
                lineTo(370f, 680f)
                close()
            }
        }.build()
        return _SwitchCamera!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchCamera: ImageVector? = null
