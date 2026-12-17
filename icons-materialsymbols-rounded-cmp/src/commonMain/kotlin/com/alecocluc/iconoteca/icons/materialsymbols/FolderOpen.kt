package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FolderOpen: ImageVector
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
                lineTo(396f, 160f)
                quadTo(408.44f, 160f, 419.72f, 165f)
                quadTo(431f, 170f, 439.09f, 178.09f)
                lineTo(481f, 220f)
                lineTo(850f, 220f)
                quadTo(862.75f, 220f, 871.38f, 228.68f)
                quadTo(880f, 237.35f, 880f, 250.18f)
                quadTo(880f, 263f, 871.38f, 271.5f)
                quadTo(862.75f, 280f, 850f, 280f)
                lineTo(455f, 280f)
                lineTo(395f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(230f, 385f)
                quadTo(235f, 365f, 251.83f, 352.5f)
                quadTo(268.65f, 340f, 289f, 340f)
                lineTo(863f, 340f)
                quadTo(892f, 340f, 910.5f, 363f)
                quadTo(929f, 386f, 921f, 415f)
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
                moveTo(140f, 387f)
                lineTo(140f, 220f)
                lineTo(140f, 387f)
                close()
                moveTo(203f, 740f)
                lineTo(287f, 400f)
                lineTo(203f, 740f)
                close()
            }
        }.build()
        return _FolderOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpen: ImageVector? = null
