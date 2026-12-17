package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarThreeQuarter12: ImageVector
    get() {
        if (_StarThreeQuarter12 != null) {
            return _StarThreeQuarter12!!
        }
        _StarThreeQuarter12 = ImageVector.Builder(
            name = "StarThreeQuarter12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7f, 2.12f)
                lineToRelative(-0.28f, -0.57f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -1.44f, 0f)
                lineTo(4.18f, 3.8f)
                lineToRelative(-2.5f, 0.36f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.44f, 1.36f)
                lineToRelative(1.8f, 1.76f)
                lineToRelative(-0.42f, 2.47f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, 1.16f, 0.85f)
                lineTo(6f, 9.43f)
                lineToRelative(1f, 0.52f)
                verticalLineTo(2.12f)
                close()
            }
        }.build()
        return _StarThreeQuarter12!!
    }

@Suppress("ObjectPropertyName")
private var _StarThreeQuarter12: ImageVector? = null
