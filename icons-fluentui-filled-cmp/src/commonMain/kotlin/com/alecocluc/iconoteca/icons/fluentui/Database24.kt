package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Database24: ImageVector
    get() {
        if (_Database24 != null) {
            return _Database24!!
        }
        _Database24 = ImageVector.Builder(
            name = "Database24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 10f)
                curveToRelative(4.42f, 0f, 8f, -1.8f, 8f, -4f)
                reflectiveCurveToRelative(-3.58f, -4f, -8f, -4f)
                reflectiveCurveToRelative(-8f, 1.8f, -8f, 4f)
                reflectiveCurveToRelative(3.58f, 4f, 8f, 4f)
                close()
                moveToRelative(6.33f, 0.17f)
                curveToRelative(0.59f, -0.3f, 1.17f, -0.67f, 1.67f, -1.12f)
                verticalLineTo(18f)
                curveToRelative(0f, 2.2f, -3.58f, 4f, -8f, 4f)
                reflectiveCurveToRelative(-8f, -1.8f, -8f, -4f)
                verticalLineTo(9.05f)
                curveToRelative(0.5f, 0.45f, 1.08f, 0.83f, 1.67f, 1.12f)
                curveToRelative(1.7f, 0.85f, 3.94f, 1.33f, 6.33f, 1.33f)
                curveToRelative(2.4f, 0f, 4.63f, -0.48f, 6.33f, -1.33f)
                close()
            }
        }.build()
        return _Database24!!
    }

@Suppress("ObjectPropertyName")
private var _Database24: ImageVector? = null
