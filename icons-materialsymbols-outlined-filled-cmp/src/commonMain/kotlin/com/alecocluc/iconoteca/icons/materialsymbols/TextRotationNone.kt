package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextRotationNone: ImageVector
    get() {
        if (_TextRotationNone != null) {
            return _TextRotationNone!!
        }
        _TextRotationNone = ImageVector.Builder(
            name = "TextRotationNone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 764f)
                lineTo(160f, 704f)
                lineTo(726f, 704f)
                lineTo(674f, 652f)
                lineTo(716f, 610f)
                lineTo(840f, 734f)
                lineTo(716f, 858f)
                lineTo(674f, 816f)
                lineTo(726f, 764f)
                lineTo(160f, 764f)
                close()
                moveTo(286f, 560f)
                lineTo(450f, 120f)
                lineTo(509f, 120f)
                lineTo(673f, 560f)
                lineTo(618f, 560f)
                lineTo(575f, 438f)
                lineTo(384f, 438f)
                lineTo(341f, 560f)
                lineTo(286f, 560f)
                close()
                moveTo(400f, 394f)
                lineTo(560f, 394f)
                lineTo(482f, 172f)
                lineTo(478f, 172f)
                lineTo(400f, 394f)
                close()
            }
        }.build()
        return _TextRotationNone!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationNone: ImageVector? = null
