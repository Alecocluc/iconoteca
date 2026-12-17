package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoreHoriz: ImageVector
    get() {
        if (_MoreHoriz != null) {
            return _MoreHoriz!!
        }
        _MoreHoriz = ImageVector.Builder(
            name = "MoreHoriz",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(207.86f, 528f)
                quadTo(188f, 528f, 174f, 513.86f)
                quadTo(160f, 499.72f, 160f, 479.86f)
                quadTo(160f, 460f, 174.14f, 446f)
                quadTo(188.28f, 432f, 208.14f, 432f)
                quadTo(228f, 432f, 242f, 446.14f)
                quadTo(256f, 460.28f, 256f, 480.14f)
                quadTo(256f, 500f, 241.86f, 514f)
                quadTo(227.72f, 528f, 207.86f, 528f)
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
                moveTo(751.86f, 528f)
                quadTo(732f, 528f, 718f, 513.86f)
                quadTo(704f, 499.72f, 704f, 479.86f)
                quadTo(704f, 460f, 718.14f, 446f)
                quadTo(732.28f, 432f, 752.14f, 432f)
                quadTo(772f, 432f, 786f, 446.14f)
                quadTo(800f, 460.28f, 800f, 480.14f)
                quadTo(800f, 500f, 785.86f, 514f)
                quadTo(771.72f, 528f, 751.86f, 528f)
                close()
            }
        }.build()
        return _MoreHoriz!!
    }

@Suppress("ObjectPropertyName")
private var _MoreHoriz: ImageVector? = null
