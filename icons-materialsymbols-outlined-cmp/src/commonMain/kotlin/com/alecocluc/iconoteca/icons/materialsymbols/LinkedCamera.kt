package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LinkedCamera: ImageVector
    get() {
        if (_LinkedCamera != null) {
            return _LinkedCamera!!
        }
        _LinkedCamera = ImageVector.Builder(
            name = "LinkedCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 523f)
                close()
                moveTo(833f, 280f)
                quadTo(833f, 199f, 776.97f, 141f)
                quadTo(720.94f, 83f, 640f, 83f)
                lineTo(640f, 40f)
                quadTo(740f, 40f, 810f, 110f)
                quadTo(880f, 180f, 880f, 280f)
                lineTo(833f, 280f)
                close()
                moveTo(746f, 280f)
                quadTo(746f, 235f, 715.5f, 204f)
                quadTo(685f, 173f, 640f, 173f)
                lineTo(640f, 127f)
                quadTo(703.75f, 127f, 748.38f, 172f)
                quadTo(793f, 217f, 789f, 280f)
                lineTo(746f, 280f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 244f, 98f, 225.5f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(600f, 180f)
                lineTo(388f, 180f)
                lineTo(315f, 267f)
                lineTo(140f, 267f)
                lineTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 320f)
                lineTo(880f, 320f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 861.5f, 822f)
                quadTo(843f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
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
            }
        }.build()
        return _LinkedCamera!!
    }

@Suppress("ObjectPropertyName")
private var _LinkedCamera: ImageVector? = null
