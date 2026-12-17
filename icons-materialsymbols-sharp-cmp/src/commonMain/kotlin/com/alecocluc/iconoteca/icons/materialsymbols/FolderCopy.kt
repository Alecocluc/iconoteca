package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FolderCopy: ImageVector
    get() {
        if (_FolderCopy != null) {
            return _FolderCopy!!
        }
        _FolderCopy = ImageVector.Builder(
            name = "FolderCopy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 840f)
                lineTo(40f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(160f, 720f)
                lineTo(160f, 80f)
                lineTo(460f, 80f)
                lineTo(540f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 720f)
                lineTo(160f, 720f)
                close()
                moveTo(220f, 660f)
                lineTo(860f, 660f)
                lineTo(860f, 220f)
                lineTo(515f, 220f)
                lineTo(435f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 660f)
                close()
                moveTo(220f, 660f)
                lineTo(220f, 140f)
                lineTo(220f, 660f)
                close()
            }
        }.build()
        return _FolderCopy!!
    }

@Suppress("ObjectPropertyName")
private var _FolderCopy: ImageVector? = null
