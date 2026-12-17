package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DocumentScanner: ImageVector
    get() {
        if (_DocumentScanner != null) {
            return _DocumentScanner!!
        }
        _DocumentScanner = ImageVector.Builder(
            name = "DocumentScanner",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 215f)
                lineTo(80f, 40f)
                lineTo(255f, 40f)
                lineTo(255f, 100f)
                lineTo(140f, 100f)
                lineTo(140f, 215f)
                lineTo(80f, 215f)
                close()
                moveTo(820f, 215f)
                lineTo(820f, 100f)
                lineTo(705f, 100f)
                lineTo(705f, 40f)
                lineTo(880f, 40f)
                lineTo(880f, 215f)
                lineTo(820f, 215f)
                close()
                moveTo(80f, 920f)
                lineTo(80f, 745f)
                lineTo(140f, 745f)
                lineTo(140f, 860f)
                lineTo(255f, 860f)
                lineTo(255f, 920f)
                lineTo(80f, 920f)
                close()
                moveTo(705f, 920f)
                lineTo(705f, 860f)
                lineTo(820f, 860f)
                lineTo(820f, 745f)
                lineTo(880f, 745f)
                lineTo(880f, 920f)
                lineTo(705f, 920f)
                close()
                moveTo(260f, 740f)
                lineTo(700f, 740f)
                lineTo(700f, 220f)
                lineTo(260f, 220f)
                lineTo(260f, 740f)
                close()
                moveTo(260f, 800f)
                quadTo(236f, 800f, 218f, 782f)
                quadTo(200f, 764f, 200f, 740f)
                lineTo(200f, 220f)
                quadTo(200f, 196f, 218f, 178f)
                quadTo(236f, 160f, 260f, 160f)
                lineTo(700f, 160f)
                quadTo(724f, 160f, 742f, 178f)
                quadTo(760f, 196f, 760f, 220f)
                lineTo(760f, 740f)
                quadTo(760f, 764f, 742f, 782f)
                quadTo(724f, 800f, 700f, 800f)
                lineTo(260f, 800f)
                close()
                moveTo(370f, 390f)
                lineTo(590f, 390f)
                lineTo(590f, 330f)
                lineTo(370f, 330f)
                lineTo(370f, 390f)
                close()
                moveTo(370f, 510f)
                lineTo(590f, 510f)
                lineTo(590f, 450f)
                lineTo(370f, 450f)
                lineTo(370f, 510f)
                close()
                moveTo(370f, 630f)
                lineTo(590f, 630f)
                lineTo(590f, 570f)
                lineTo(370f, 570f)
                lineTo(370f, 630f)
                close()
                moveTo(260f, 740f)
                lineTo(260f, 220f)
                lineTo(260f, 740f)
                close()
            }
        }.build()
        return _DocumentScanner!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentScanner: ImageVector? = null
