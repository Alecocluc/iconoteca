package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Drafts: ImageVector
    get() {
        if (_Drafts != null) {
            return _Drafts!!
        }
        _Drafts = ImageVector.Builder(
            name = "Drafts",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.99f, 6.86f)
                lineTo(12f, 1f)
                lineTo(2f, 6.86f)
                verticalLineTo(20f)
                horizontalLineToRelative(20f)
                lineToRelative(-0.01f, -13.14f)
                close()
                moveTo(12f, 13f)
                lineTo(3.74f, 7.84f)
                lineTo(12f, 3f)
                lineToRelative(8.26f, 4.84f)
                lineTo(12f, 13f)
                close()
            }
        }.build()
        return _Drafts!!
    }

@Suppress("ObjectPropertyName")
private var _Drafts: ImageVector? = null
