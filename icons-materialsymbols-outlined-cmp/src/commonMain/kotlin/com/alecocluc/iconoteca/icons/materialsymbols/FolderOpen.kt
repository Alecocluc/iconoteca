package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FolderOpen: ImageVector
    get() {
        if (_FolderOpen != null) {
            return _FolderOpen!!
        }
        _FolderOpen = ImageVector.Builder(
            name = "FolderOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(117f, 800f, 98.5f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98.5f, 178.5f)
                quadTo(117f, 160f, 140f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(455f, 280f)
                lineTo(395f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(242f, 340f)
                lineTo(940f, 340f)
                lineTo(833f, 754f)
                quadTo(827f, 778f, 811f, 789f)
                quadTo(795f, 800f, 770f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(203f, 740f)
                lineTo(775f, 740f)
                lineTo(859f, 400f)
                lineTo(287f, 400f)
                lineTo(203f, 740f)
                close()
                moveTo(203f, 740f)
                lineTo(287f, 400f)
                lineTo(203f, 740f)
                close()
                moveTo(140f, 280f)
                lineTo(140f, 220f)
                lineTo(140f, 280f)
                close()
            }
        }.build()
        return _FolderOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen: ImageVector? = null
