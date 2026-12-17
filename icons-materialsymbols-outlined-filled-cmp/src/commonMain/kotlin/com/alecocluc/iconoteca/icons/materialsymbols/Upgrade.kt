package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Upgrade: ImageVector
    get() {
        if (_Upgrade != null) {
            return _Upgrade!!
        }
        _Upgrade = ImageVector.Builder(
            name = "Upgrade",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 800f)
                lineTo(280f, 740f)
                lineTo(680f, 740f)
                lineTo(680f, 800f)
                lineTo(280f, 800f)
                close()
                moveTo(450f, 630f)
                lineTo(450f, 274f)
                lineTo(329f, 395f)
                lineTo(287f, 353f)
                lineTo(480f, 160f)
                lineTo(673f, 353f)
                lineTo(631f, 395f)
                lineTo(510f, 274f)
                lineTo(510f, 630f)
                lineTo(450f, 630f)
                close()
            }
        }.build()
        return _Upgrade!!
    }

@Suppress("ObjectPropertyName")
private var _Upgrade: ImageVector? = null
