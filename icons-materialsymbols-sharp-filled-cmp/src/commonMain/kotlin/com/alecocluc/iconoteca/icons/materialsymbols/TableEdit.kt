package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TableEdit: ImageVector
    get() {
        if (_TableEdit != null) {
            return _TableEdit!!
        }
        _TableEdit = ImageVector.Builder(
            name = "TableEdit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 560f)
                lineTo(120f, 340f)
                lineTo(450f, 340f)
                lineTo(450f, 560f)
                lineTo(120f, 560f)
                close()
                moveTo(120f, 280f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 280f)
                lineTo(120f, 280f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 620f)
                lineTo(450f, 620f)
                lineTo(450f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(510f, 560f)
                lineTo(510f, 340f)
                lineTo(840f, 340f)
                lineTo(619f, 560f)
                lineTo(510f, 560f)
                close()
                moveTo(520f, 880f)
                lineTo(520f, 757f)
                lineTo(783f, 495f)
                lineTo(905f, 617f)
                lineTo(643f, 880f)
                lineTo(520f, 880f)
                close()
                moveTo(783f, 656f)
                lineTo(820f, 617f)
                lineTo(783f, 580f)
                lineTo(745f, 618f)
                lineTo(783f, 656f)
                close()
            }
        }.build()
        return _TableEdit!!
    }

@Suppress("ObjectPropertyName")
private var _TableEdit: ImageVector? = null
