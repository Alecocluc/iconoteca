package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RemoveRoad: ImageVector
    get() {
        if (_RemoveRoad != null) {
            return _RemoveRoad!!
        }
        _RemoveRoad = ImageVector.Builder(
            name = "RemoveRoad",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(740f, 521f)
                lineTo(740f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 521f)
                lineTo(740f, 521f)
                close()
                moveTo(160f, 800f)
                lineTo(160f, 160f)
                lineTo(220f, 160f)
                lineTo(220f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(450f, 307f)
                lineTo(450f, 160f)
                lineTo(510f, 160f)
                lineTo(510f, 307f)
                lineTo(450f, 307f)
                close()
                moveTo(450f, 553f)
                lineTo(450f, 406f)
                lineTo(510f, 406f)
                lineTo(510f, 553f)
                lineTo(450f, 553f)
                close()
                moveTo(450f, 800f)
                lineTo(450f, 652f)
                lineTo(510f, 652f)
                lineTo(510f, 800f)
                lineTo(450f, 800f)
                close()
                moveTo(644f, 834f)
                lineTo(728f, 750f)
                lineTo(643f, 665f)
                lineTo(686f, 622f)
                lineTo(770.5f, 707f)
                lineTo(855f, 622f)
                lineTo(898f, 665f)
                lineTo(814f, 749.5f)
                lineTo(898f, 834f)
                lineTo(855f, 877f)
                lineTo(771f, 792f)
                lineTo(686f, 877f)
                lineTo(644f, 834f)
                close()
            }
        }.build()
        return _RemoveRoad!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveRoad: ImageVector? = null
