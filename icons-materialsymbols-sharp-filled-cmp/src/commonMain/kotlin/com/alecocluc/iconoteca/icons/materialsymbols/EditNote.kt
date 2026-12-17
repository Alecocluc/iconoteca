package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.EditNote: ImageVector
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
                lineTo(783f, 415f)
                lineTo(905f, 537f)
                lineTo(643f, 800f)
                lineTo(520f, 800f)
                close()
                moveTo(783f, 576f)
                lineTo(820f, 537f)
                lineTo(783f, 500f)
                lineTo(745f, 538f)
                lineTo(783f, 576f)
                close()
            }
        }.build()
        return _EditNote!!
    }

@Suppress("ObjectPropertyName")
private var _EditNote: ImageVector? = null
