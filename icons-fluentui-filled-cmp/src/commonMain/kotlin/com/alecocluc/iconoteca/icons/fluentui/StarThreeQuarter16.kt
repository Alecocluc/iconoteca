package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarThreeQuarter16: ImageVector
    get() {
        if (_StarThreeQuarter16 != null) {
            return _StarThreeQuarter16!!
        }
        _StarThreeQuarter16 = ImageVector.Builder(
            name = "StarThreeQuarter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.2f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 1.6f, 0f)
                lineTo(10f, 4.52f)
                verticalLineToRelative(8.88f)
                lineToRelative(-2f, -1.05f)
                lineToRelative(-3.04f, 1.6f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.3f, -0.95f)
                lineToRelative(0.57f, -3.39f)
                lineToRelative(-2.46f, -2.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, -1.53f)
                lineToRelative(3.4f, -0.5f)
                lineTo(7.2f, 2.1f)
                close()
            }
        }.build()
        return _StarThreeQuarter16!!
    }

@Suppress("ObjectPropertyName")
private var _StarThreeQuarter16: ImageVector? = null
