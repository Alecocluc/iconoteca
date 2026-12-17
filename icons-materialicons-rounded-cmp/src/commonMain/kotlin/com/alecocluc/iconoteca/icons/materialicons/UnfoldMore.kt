package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.UnfoldMore: ImageVector
    get() {
        if (_UnfoldMore != null) {
            return _UnfoldMore!!
        }
        _UnfoldMore = ImageVector.Builder(
            name = "UnfoldMore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 5.83f)
                lineToRelative(2.46f, 2.46f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(12.7f, 3.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(8.12f, 6.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineTo(12f, 5.83f)
                close()
                moveToRelative(0f, 12.34f)
                lineToRelative(-2.46f, -2.46f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(3.17f, 3.18f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(3.17f, -3.17f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineTo(12f, 18.17f)
                close()
            }
        }.build()
        return _UnfoldMore!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldMore: ImageVector? = null
