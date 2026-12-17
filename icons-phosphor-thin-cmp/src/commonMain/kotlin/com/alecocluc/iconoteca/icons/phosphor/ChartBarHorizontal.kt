package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChartBarHorizontal: ImageVector
    get() {
        if (_ChartBarHorizontal != null) {
            return _ChartBarHorizontal!!
        }
        _ChartBarHorizontal = ImageVector.Builder(
            name = "ChartBarHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 100f)
                horizontalLineTo(172f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(44f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(204f)
                horizontalLineToRelative(92f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(156f)
                horizontalLineToRelative(76f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(104f)
                arcTo(4f, 4f, 0f, false, false, 216f, 100f)
                close()
                moveTo(164f, 60f)
                verticalLineToRelative(40f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                close()
                moveTo(132f, 196f)
                horizontalLineTo(44f)
                verticalLineTo(156f)
                horizontalLineToRelative(88f)
                close()
                moveToRelative(80f, -48f)
                horizontalLineTo(44f)
                verticalLineTo(108f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _ChartBarHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ChartBarHorizontal: ImageVector? = null
