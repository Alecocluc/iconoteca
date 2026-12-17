package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.WorkUpdate: ImageVector
    get() {
        if (_WorkUpdate != null) {
            return _WorkUpdate!!
        }
        _WorkUpdate = ImageVector.Builder(
            name = "WorkUpdate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(720f, 834f)
                lineTo(833f, 721f)
                lineTo(812f, 700f)
                lineTo(735f, 777f)
                lineTo(735f, 606f)
                lineTo(705f, 606f)
                lineTo(705f, 777f)
                lineTo(628f, 700f)
                lineTo(607f, 721f)
                lineTo(720f, 834f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(584f, 856f)
                quadTo(527f, 799f, 527f, 720f)
                quadTo(527f, 641f, 584f, 584f)
                quadTo(641f, 527f, 720f, 527f)
                quadTo(799f, 527f, 856f, 584f)
                quadTo(913f, 641f, 913f, 720f)
                quadTo(913f, 799f, 856f, 856f)
                quadTo(799f, 913f, 720f, 913f)
                quadTo(641f, 913f, 584f, 856f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 525f)
                quadTo(846f, 497f, 805f, 482f)
                quadTo(764f, 467f, 720f, 467f)
                quadTo(616f, 467f, 541.5f, 541.5f)
                quadTo(467f, 616f, 467f, 720f)
                quadTo(467f, 755f, 474.5f, 782f)
                quadTo(482f, 809f, 498f, 840f)
                lineTo(80f, 840f)
                close()
            }
        }.build()
        return _WorkUpdate!!
    }

@Suppress("ObjectPropertyName")
private var _WorkUpdate: ImageVector? = null
