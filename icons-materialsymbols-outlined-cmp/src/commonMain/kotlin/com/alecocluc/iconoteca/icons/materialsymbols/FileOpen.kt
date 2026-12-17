package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FileOpen: ImageVector
    get() {
        if (_FileOpen != null) {
            return _FileOpen!!
        }
        _FileOpen = ImageVector.Builder(
            name = "FileOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(560f, 80f)
                lineTo(800f, 320f)
                lineTo(800f, 590f)
                lineTo(740f, 590f)
                lineTo(740f, 360f)
                lineTo(520f, 360f)
                lineTo(520f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(630f, 820f)
                lineTo(630f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(878f, 881f)
                lineTo(750f, 753f)
                lineTo(750f, 878f)
                lineTo(690f, 878f)
                lineTo(690f, 650f)
                lineTo(918f, 650f)
                lineTo(918f, 710f)
                lineTo(792f, 710f)
                lineTo(920f, 838f)
                lineTo(878f, 881f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _FileOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FileOpen: ImageVector? = null
