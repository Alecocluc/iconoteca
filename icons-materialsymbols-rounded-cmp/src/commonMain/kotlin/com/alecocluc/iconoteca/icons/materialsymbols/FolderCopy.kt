package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FolderCopy: ImageVector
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
                moveTo(100f, 840f)
                quadTo(75.25f, 840f, 57.63f, 822.37f)
                quadTo(40f, 804.75f, 40f, 780f)
                lineTo(40f, 250f)
                quadTo(40f, 237.25f, 48.68f, 228.62f)
                quadTo(57.35f, 220f, 70.18f, 220f)
                quadTo(83f, 220f, 91.5f, 228.62f)
                quadTo(100f, 237.25f, 100f, 250f)
                lineTo(100f, 780f)
                lineTo(810f, 780f)
                quadTo(822.75f, 780f, 831.38f, 788.68f)
                quadTo(840f, 797.35f, 840f, 810.18f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(100f, 840f)
                close()
                moveTo(220f, 720f)
                quadTo(195.25f, 720f, 177.63f, 702.37f)
                quadTo(160f, 684.75f, 160f, 660f)
                lineTo(160f, 140f)
                quadTo(160f, 115.25f, 177.63f, 97.62f)
                quadTo(195.25f, 80f, 220f, 80f)
                lineTo(435f, 80f)
                quadTo(447.44f, 80f, 458.72f, 85f)
                quadTo(470f, 90f, 478f, 98f)
                lineTo(540f, 160f)
                lineTo(860f, 160f)
                quadTo(884.75f, 160f, 902.38f, 177.62f)
                quadTo(920f, 195.25f, 920f, 220f)
                lineTo(920f, 660f)
                quadTo(920f, 684.75f, 902.38f, 702.37f)
                quadTo(884.75f, 720f, 860f, 720f)
                lineTo(220f, 720f)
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
