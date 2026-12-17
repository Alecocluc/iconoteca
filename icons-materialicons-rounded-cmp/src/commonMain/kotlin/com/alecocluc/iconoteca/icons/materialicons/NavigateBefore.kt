package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NavigateBefore: ImageVector
    get() {
        if (_NavigateBefore != null) {
            return _NavigateBefore!!
        }
        _NavigateBefore = ImageVector.Builder(
            name = "NavigateBefore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.91f, 6.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(8.91f, 11.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(11.03f, 12f)
                lineToRelative(3.88f, -3.88f)
                curveToRelative(0.38f, -0.39f, 0.38f, -1.03f, 0f, -1.41f)
                close()
            }
        }.build()
        return _NavigateBefore!!
    }

@Suppress("ObjectPropertyName")
private var _NavigateBefore: ImageVector? = null
