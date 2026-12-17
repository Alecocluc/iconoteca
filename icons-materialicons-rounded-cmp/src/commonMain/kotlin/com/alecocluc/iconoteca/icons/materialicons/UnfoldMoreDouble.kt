package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.UnfoldMoreDouble: ImageVector
    get() {
        if (_UnfoldMoreDouble != null) {
            return _UnfoldMoreDouble!!
        }
        _UnfoldMoreDouble = ImageVector.Builder(
            name = "UnfoldMoreDouble",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.53f, 5.29f)
                lineTo(12f, 2.83f)
                lineToRelative(2.46f, 2.46f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(12.7f, 0.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(8.12f, 3.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.53f, 10.29f)
                lineTo(12f, 7.83f)
                lineToRelative(2.46f, 2.46f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(12.7f, 5.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(8.12f, 8.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                close()
                moveToRelative(4.94f, 3.42f)
                lineTo(12f, 16.17f)
                lineToRelative(-2.46f, -2.46f)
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
                moveTo(14.47f, 18.72f)
                lineTo(12f, 21.17f)
                lineToRelative(-2.46f, -2.46f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(3.17f, 3.18f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(3.17f, -3.17f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                close()
            }
        }.build()
        return _UnfoldMoreDouble!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldMoreDouble: ImageVector? = null
