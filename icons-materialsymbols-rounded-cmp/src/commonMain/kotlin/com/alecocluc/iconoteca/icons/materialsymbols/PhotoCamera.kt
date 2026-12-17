package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PhotoCamera: ImageVector
    get() {
        if (_PhotoCamera != null) {
            return _PhotoCamera!!
        }
        _PhotoCamera = ImageVector.Builder(
            name = "PhotoCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479.5f, 693f)
                quadTo(552f, 693f, 601f, 644f)
                quadTo(650f, 595f, 650f, 522.5f)
                quadTo(650f, 450f, 601f, 401.5f)
                quadTo(552f, 353f, 479.5f, 353f)
                quadTo(407f, 353f, 358.5f, 401.5f)
                quadTo(310f, 450f, 310f, 522.5f)
                quadTo(310f, 595f, 358.5f, 644f)
                quadTo(407f, 693f, 479.5f, 693f)
                close()
                moveTo(479.5f, 633f)
                quadTo(432f, 633f, 401f, 601.5f)
                quadTo(370f, 570f, 370f, 522.5f)
                quadTo(370f, 475f, 401f, 444f)
                quadTo(432f, 413f, 479.5f, 413f)
                quadTo(527f, 413f, 558.5f, 444f)
                quadTo(590f, 475f, 590f, 522.5f)
                quadTo(590f, 570f, 558.5f, 601.5f)
                quadTo(527f, 633f, 479.5f, 633f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 244f, 98f, 225.5f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(342f, 141f)
                quadTo(350f, 130f, 362f, 125f)
                quadTo(374f, 120f, 388f, 120f)
                lineTo(572f, 120f)
                quadTo(586f, 120f, 598f, 125f)
                quadTo(610f, 130f, 618f, 141f)
                lineTo(673f, 207f)
                lineTo(820f, 207f)
                quadTo(843f, 207f, 861.5f, 225.5f)
                quadTo(880f, 244f, 880f, 267f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 861.5f, 822f)
                quadTo(843f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 267f)
                lineTo(645f, 267f)
                lineTo(572f, 180f)
                lineTo(388f, 180f)
                lineTo(315f, 267f)
                lineTo(140f, 267f)
                lineTo(140f, 780f)
                close()
                moveTo(480f, 523f)
                close()
            }
        }.build()
        return _PhotoCamera!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoCamera: ImageVector? = null
