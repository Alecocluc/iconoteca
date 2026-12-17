package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EditNote: ImageVector
    get() {
        if (_EditNote != null) {
            return _EditNote!!
        }
        _EditNote = ImageVector.Builder(
            name = "EditNote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 550f)
                lineTo(160f, 490f)
                lineTo(460f, 490f)
                lineTo(460f, 550f)
                lineTo(160f, 550f)
                close()
                moveTo(160f, 385f)
                lineTo(160f, 325f)
                lineTo(630f, 325f)
                lineTo(630f, 385f)
                lineTo(160f, 385f)
                close()
                moveTo(160f, 220f)
                lineTo(160f, 160f)
                lineTo(630f, 160f)
                lineTo(630f, 220f)
                lineTo(160f, 220f)
                close()
                moveTo(520f, 800f)
                lineTo(520f, 677f)
                lineTo(741f, 457f)
                quadTo(750f, 448f, 761f, 444f)
                quadTo(772f, 440f, 783f, 440f)
                quadTo(795f, 440f, 806f, 444.5f)
                quadTo(817f, 449f, 826f, 458f)
                lineTo(863f, 495f)
                quadTo(872f, 504f, 876f, 515f)
                quadTo(880f, 526f, 880f, 537f)
                quadTo(880f, 548f, 875.5f, 559.5f)
                quadTo(871f, 571f, 862.09f, 580f)
                lineTo(643f, 800f)
                lineTo(520f, 800f)
                close()
                moveTo(820f, 537f)
                lineTo(783f, 500f)
                lineTo(820f, 537f)
                close()
                moveTo(580f, 740f)
                lineTo(618f, 740f)
                lineTo(739f, 618f)
                lineTo(721f, 599f)
                lineTo(702f, 581f)
                lineTo(580f, 702f)
                lineTo(580f, 740f)
                close()
                moveTo(721f, 599f)
                lineTo(702f, 581f)
                lineTo(739f, 618f)
                lineTo(721f, 599f)
                close()
            }
        }.build()
        return _EditNote!!
    }

@Suppress("ObjectPropertyName")
private var _EditNote: ImageVector? = null
