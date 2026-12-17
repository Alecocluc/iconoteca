package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Desk: ImageVector
    get() {
        if (_Desk != null) {
            return _Desk!!
        }
        _Desk = ImageVector.Builder(
            name = "Desk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 720f)
                lineTo(80f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 720f)
                lineTo(820f, 720f)
                lineTo(820f, 620f)
                lineTo(630f, 620f)
                lineTo(630f, 720f)
                lineTo(570f, 720f)
                lineTo(570f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(630f, 400f)
                lineTo(820f, 400f)
                lineTo(820f, 300f)
                lineTo(630f, 300f)
                lineTo(630f, 400f)
                close()
                moveTo(630f, 560f)
                lineTo(820f, 560f)
                lineTo(820f, 460f)
                lineTo(630f, 460f)
                lineTo(630f, 560f)
                close()
            }
        }.build()
        return _Desk!!
    }

@Suppress("ObjectPropertyName")
private var _Desk: ImageVector? = null
