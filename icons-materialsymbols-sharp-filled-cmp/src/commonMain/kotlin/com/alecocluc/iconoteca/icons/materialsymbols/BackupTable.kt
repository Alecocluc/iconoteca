package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BackupTable: ImageVector
    get() {
        if (_BackupTable != null) {
            return _BackupTable!!
        }
        _BackupTable = ImageVector.Builder(
            name = "BackupTable",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 700f)
                lineTo(510f, 700f)
                lineTo(510f, 450f)
                lineTo(260f, 450f)
                lineTo(260f, 700f)
                close()
                moveTo(260f, 390f)
                lineTo(820f, 390f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 390f)
                close()
                moveTo(570f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 450f)
                lineTo(570f, 450f)
                lineTo(570f, 700f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _BackupTable!!
    }

@Suppress("ObjectPropertyName")
private var _BackupTable: ImageVector? = null
