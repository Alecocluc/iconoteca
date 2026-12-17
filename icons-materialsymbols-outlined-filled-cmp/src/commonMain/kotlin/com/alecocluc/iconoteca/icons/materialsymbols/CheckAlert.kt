package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CheckAlert: ImageVector
    get() {
        if (_CheckAlert != null) {
            return _CheckAlert!!
        }
        _CheckAlert = ImageVector.Builder(
            name = "CheckAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(378f, 714f)
                lineTo(154f, 490f)
                lineTo(197f, 447f)
                lineTo(378f, 628f)
                lineTo(762f, 244f)
                lineTo(805f, 287f)
                lineTo(378f, 714f)
                close()
                moveTo(588f, 863.5f)
                quadTo(532f, 808f, 532f, 730f)
                quadTo(532f, 651f, 588f, 595f)
                quadTo(644f, 539f, 722f, 539f)
                quadTo(800f, 539f, 856f, 595f)
                quadTo(912f, 651f, 912f, 730f)
                quadTo(912f, 808f, 856f, 863.5f)
                quadTo(800f, 919f, 722f, 919f)
                quadTo(644f, 919f, 588f, 863.5f)
                close()
                moveTo(722f, 843f)
                quadTo(731f, 843f, 737.5f, 837f)
                quadTo(744f, 831f, 744f, 821f)
                quadTo(744f, 811f, 737.5f, 805f)
                quadTo(731f, 799f, 722f, 799f)
                quadTo(712f, 799f, 706f, 805f)
                quadTo(700f, 811f, 700f, 821f)
                quadTo(700f, 831f, 706f, 837f)
                quadTo(712f, 843f, 722f, 843f)
                close()
                moveTo(704f, 758f)
                lineTo(739f, 758f)
                lineTo(739f, 615f)
                lineTo(704f, 615f)
                lineTo(704f, 758f)
                close()
            }
        }.build()
        return _CheckAlert!!
    }

@Suppress("ObjectPropertyName")
private var _CheckAlert: ImageVector? = null
