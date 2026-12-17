package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BreakfastDining: ImageVector
    get() {
        if (_BreakfastDining != null) {
            return _BreakfastDining!!
        }
        _BreakfastDining = ImageVector.Builder(
            name = "BreakfastDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.85f, 3f)
                horizontalLineTo(6.14f)
                curveTo(4.15f, 3f, 2.36f, 4.39f, 2.05f, 6.36f)
                curveToRelative(-0.27f, 1.75f, 0.59f, 3.29f, 1.95f, 4.09f)
                verticalLineTo(21f)
                horizontalLineToRelative(16f)
                verticalLineTo(10.45f)
                arcToRelative(3.996f, 3.996f, 0f, false, false, 1.95f, -4.11f)
                curveTo(21.63f, 4.38f, 19.83f, 3f, 17.85f, 3f)
                close()
                moveToRelative(-1.44f, 10f)
                lineTo(12f, 17.42f)
                lineTo(7.59f, 13f)
                lineTo(12f, 8.59f)
                lineTo(16.41f, 13f)
                close()
            }
        }.build()
        return _BreakfastDining!!
    }

@Suppress("ObjectPropertyName")
private var _BreakfastDining: ImageVector? = null
