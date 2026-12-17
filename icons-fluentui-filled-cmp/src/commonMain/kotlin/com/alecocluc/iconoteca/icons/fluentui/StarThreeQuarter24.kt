package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarThreeQuarter24: ImageVector
    get() {
        if (_StarThreeQuarter24 != null) {
            return _StarThreeQuarter24!!
        }
        _StarThreeQuarter24 = ImageVector.Builder(
            name = "StarThreeQuarter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 6.73f)
                lineTo(13.21f, 3.1f)
                curveToRelative(-0.25f, -0.5f, -0.73f, -0.75f, -1.21f, -0.75f)
                reflectiveCurveToRelative(-0.96f, 0.25f, -1.21f, 0.75f)
                lineTo(8.43f, 7.88f)
                lineToRelative(-5.27f, 0.77f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -0.75f, 2.3f)
                lineToRelative(3.81f, 3.72f)
                lineToRelative(-0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, 1.96f, 1.42f)
                lineTo(12f, 18.86f)
                lineToRelative(3f, 1.58f)
                verticalLineTo(6.73f)
                close()
            }
        }.build()
        return _StarThreeQuarter24!!
    }

@Suppress("ObjectPropertyName")
private var _StarThreeQuarter24: ImageVector? = null
