package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ImageAspectRatio: ImageVector
    get() {
        if (_ImageAspectRatio != null) {
            return _ImageAspectRatio!!
        }
        _ImageAspectRatio = ImageVector.Builder(
            name = "ImageAspectRatio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241f, 461f)
                lineTo(301f, 461f)
                lineTo(301f, 401f)
                lineTo(241f, 401f)
                lineTo(241f, 461f)
                close()
                moveTo(411f, 461f)
                lineTo(471f, 461f)
                lineTo(471f, 401f)
                lineTo(411f, 401f)
                lineTo(411f, 461f)
                close()
                moveTo(579f, 636f)
                lineTo(639f, 636f)
                lineTo(639f, 576f)
                lineTo(579f, 576f)
                lineTo(579f, 636f)
                close()
                moveTo(579f, 461f)
                lineTo(639f, 461f)
                lineTo(639f, 401f)
                lineTo(579f, 401f)
                lineTo(579f, 461f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _ImageAspectRatio!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAspectRatio: ImageVector? = null
