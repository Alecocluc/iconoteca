package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.West: ImageVector
    get() {
        if (_West != null) {
            return _West!!
        }
        _West = ImageVector.Builder(
            name = "West",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.7f, 18.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(5.83f, 13f)
                horizontalLineTo(21f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(5.83f)
                lineToRelative(3.88f, -3.88f)
                arcTo(0.996f, 0.996f, 0f, true, false, 8.3f, 5.71f)
                lineTo(2.7f, 11.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(5.59f, 5.59f)
                curveToRelative(0.39f, 0.38f, 1.03f, 0.38f, 1.41f, 0f)
                close()
            }
        }.build()
        return _West!!
    }

@Suppress("ObjectPropertyName")
private var _West: ImageVector? = null
