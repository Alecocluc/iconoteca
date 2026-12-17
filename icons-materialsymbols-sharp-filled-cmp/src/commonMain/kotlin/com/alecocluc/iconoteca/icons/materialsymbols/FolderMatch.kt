package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FolderMatch: ImageVector
    get() {
        if (_FolderMatch != null) {
            return _FolderMatch!!
        }
        _FolderMatch = ImageVector.Builder(
            name = "FolderMatch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(358f, 774f)
                quadTo(277f, 742f, 224f, 673.5f)
                quadTo(171f, 605f, 160f, 518f)
                lineTo(220f, 518f)
                quadTo(229f, 580f, 266f, 629.5f)
                quadTo(303f, 679f, 358f, 708f)
                lineTo(358f, 774f)
                close()
                moveTo(450f, 880f)
                lineTo(450f, 532f)
                lineTo(619f, 532f)
                lineTo(659f, 594f)
                lineTo(880f, 594f)
                lineTo(880f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(80f, 428f)
                lineTo(80f, 80f)
                lineTo(249f, 80f)
                lineTo(289f, 142f)
                lineTo(510f, 142f)
                lineTo(510f, 428f)
                lineTo(80f, 428f)
                close()
                moveTo(740f, 480f)
                quadTo(740f, 408f, 702f, 347.5f)
                quadTo(664f, 287f, 600f, 254f)
                lineTo(600f, 188f)
                quadTo(691f, 224f, 745.5f, 303.5f)
                quadTo(800f, 383f, 800f, 480f)
                lineTo(740f, 480f)
                close()
            }
        }.build()
        return _FolderMatch!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMatch: ImageVector? = null
