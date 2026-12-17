package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarThreeQuarter28: ImageVector
    get() {
        if (_StarThreeQuarter28 != null) {
            return _StarThreeQuarter28!!
        }
        _StarThreeQuarter28 = ImageVector.Builder(
            name = "StarThreeQuarter28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7.35f)
                lineTo(15.3f, 3.9f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-2.69f, 5.45f)
                lineToRelative(-6.02f, 0.87f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, -0.8f, 2.48f)
                lineToRelative(4.35f, 4.24f)
                lineToRelative(-1.02f, 6f)
                arcToRelative(1.45f, 1.45f, 0f, false, false, 2.1f, 1.52f)
                lineTo(14f, 21.64f)
                lineToRelative(3f, 1.58f)
                verticalLineTo(7.35f)
                close()
            }
        }.build()
        return _StarThreeQuarter28!!
    }

@Suppress("ObjectPropertyName")
private var _StarThreeQuarter28: ImageVector? = null
