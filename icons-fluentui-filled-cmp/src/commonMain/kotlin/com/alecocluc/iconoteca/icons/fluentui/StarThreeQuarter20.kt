package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarThreeQuarter20: ImageVector
    get() {
        if (_StarThreeQuarter20 != null) {
            return _StarThreeQuarter20!!
        }
        _StarThreeQuarter20 = ImageVector.Builder(
            name = "StarThreeQuarter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.13f)
                lineTo(10.9f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                lineTo(7.17f, 6.8f)
                lineToRelative(-4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, false, -0.56f, 1.7f)
                lineToRelative(3.13f, 3.05f)
                lineToRelative(-0.74f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, 1.05f)
                lineTo(10f, 15.51f)
                lineToRelative(2f, 1.05f)
                verticalLineTo(5.13f)
                close()
            }
        }.build()
        return _StarThreeQuarter20!!
    }

@Suppress("ObjectPropertyName")
private var _StarThreeQuarter20: ImageVector? = null
