package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.UnfoldLessDouble: ImageVector
    get() {
        if (_UnfoldLessDouble != null) {
            return _UnfoldLessDouble!!
        }
        _UnfoldLessDouble = ImageVector.Builder(
            name = "UnfoldLessDouble",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.46f, 5.7f)
                lineToRelative(-2.47f, 2.46f)
                lineTo(9.53f, 5.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(3.17f, 3.18f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(3.17f, -3.18f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.46f, 0.7f)
                lineToRelative(-2.47f, 2.46f)
                lineTo(9.53f, 0.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(3.17f, 3.18f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(3.17f, -3.18f)
                arcTo(0.996f, 0.996f, 0f, true, false, 14.46f, 0.7f)
                close()
                moveTo(9.54f, 23.3f)
                lineToRelative(2.47f, -2.46f)
                lineToRelative(2.46f, 2.46f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-3.17f, -3.18f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-3.17f, 3.18f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.54f, 18.29f)
                lineToRelative(2.47f, -2.45f)
                lineToRelative(2.46f, 2.46f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-3.17f, -3.18f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-3.17f, 3.17f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                close()
            }
        }.build()
        return _UnfoldLessDouble!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldLessDouble: ImageVector? = null
