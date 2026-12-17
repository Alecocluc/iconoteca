package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TableView: ImageVector
    get() {
        if (_TableView != null) {
            return _TableView!!
        }
        _TableView = ImageVector.Builder(
            name = "TableView",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 880f)
                quadTo(276f, 880f, 258f, 862f)
                quadTo(240f, 844f, 240f, 820f)
                lineTo(240f, 300f)
                quadTo(240f, 276f, 258f, 258f)
                quadTo(276f, 240f, 300f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(300f, 880f)
                close()
                moveTo(300f, 820f)
                lineTo(530f, 820f)
                lineTo(530f, 673f)
                lineTo(300f, 673f)
                lineTo(300f, 820f)
                close()
                moveTo(590f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 673f)
                lineTo(590f, 673f)
                lineTo(590f, 820f)
                close()
                moveTo(80f, 716f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(716f, 80f)
                lineTo(716f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 716f)
                lineTo(80f, 716f)
                close()
                moveTo(300f, 613f)
                lineTo(530f, 613f)
                lineTo(530f, 465f)
                lineTo(300f, 465f)
                lineTo(300f, 613f)
                close()
                moveTo(590f, 613f)
                lineTo(820f, 613f)
                lineTo(820f, 465f)
                lineTo(590f, 465f)
                lineTo(590f, 613f)
                close()
                moveTo(300f, 405f)
                lineTo(820f, 405f)
                lineTo(820f, 300f)
                lineTo(300f, 300f)
                lineTo(300f, 405f)
                close()
            }
        }.build()
        return _TableView!!
    }

@Suppress("ObjectPropertyName")
private var _TableView: ImageVector? = null
