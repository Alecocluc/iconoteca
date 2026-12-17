package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoreVert: ImageVector
    get() {
        if (_MoreVert != null) {
            return _MoreVert!!
        }
        _MoreVert = ImageVector.Builder(
            name = "MoreVert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479.86f, 800f)
                quadTo(460f, 800f, 446f, 785.86f)
                quadTo(432f, 771.72f, 432f, 751.86f)
                quadTo(432f, 732f, 446.14f, 718f)
                quadTo(460.28f, 704f, 480.14f, 704f)
                quadTo(500f, 704f, 514f, 718.14f)
                quadTo(528f, 732.28f, 528f, 752.14f)
                quadTo(528f, 772f, 513.86f, 786f)
                quadTo(499.72f, 800f, 479.86f, 800f)
                close()
                moveTo(479.86f, 528f)
                quadTo(460f, 528f, 446f, 513.86f)
                quadTo(432f, 499.72f, 432f, 479.86f)
                quadTo(432f, 460f, 446.14f, 446f)
                quadTo(460.28f, 432f, 480.14f, 432f)
                quadTo(500f, 432f, 514f, 446.14f)
                quadTo(528f, 460.28f, 528f, 480.14f)
                quadTo(528f, 500f, 513.86f, 514f)
                quadTo(499.72f, 528f, 479.86f, 528f)
                close()
                moveTo(479.86f, 256f)
                quadTo(460f, 256f, 446f, 241.86f)
                quadTo(432f, 227.72f, 432f, 207.86f)
                quadTo(432f, 188f, 446.14f, 174f)
                quadTo(460.28f, 160f, 480.14f, 160f)
                quadTo(500f, 160f, 514f, 174.14f)
                quadTo(528f, 188.28f, 528f, 208.14f)
                quadTo(528f, 228f, 513.86f, 242f)
                quadTo(499.72f, 256f, 479.86f, 256f)
                close()
            }
        }.build()
        return _MoreVert!!
    }

@Suppress("ObjectPropertyName")
private var _MoreVert: ImageVector? = null
