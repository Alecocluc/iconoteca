package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.UnfoldLess: ImageVector
    get() {
        if (_UnfoldLess != null) {
            return _UnfoldLess!!
        }
        _UnfoldLess = ImageVector.Builder(
            name = "UnfoldLess",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.12f, 19.3f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineTo(12f, 16.83f)
                lineToRelative(2.47f, 2.47f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-3.17f, -3.17f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-3.17f, 3.17f)
                curveToRelative(-0.4f, 0.38f, -0.4f, 1.02f, -0.01f, 1.41f)
                close()
                moveToRelative(7.76f, -14.6f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(12f, 7.17f)
                lineTo(9.53f, 4.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveToRelative(-0.39f, 0.39f, -0.39f, 1.03f, 0f, 1.42f)
                lineToRelative(3.17f, 3.17f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(3.17f, -3.17f)
                curveToRelative(0.4f, -0.39f, 0.4f, -1.03f, 0.01f, -1.42f)
                close()
            }
        }.build()
        return _UnfoldLess!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldLess: ImageVector? = null
