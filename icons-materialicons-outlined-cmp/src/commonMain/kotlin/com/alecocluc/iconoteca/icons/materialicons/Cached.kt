package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Cached: ImageVector
    get() {
        if (_Cached != null) {
            return _Cached!!
        }
        _Cached = ImageVector.Builder(
            name = "Cached",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19f, 8f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(3f)
                curveToRelative(0f, 3.31f, -2.69f, 6f, -6f, 6f)
                arcToRelative(5.87f, 5.87f, 0f, false, true, -2.8f, -0.7f)
                lineToRelative(-1.46f, 1.46f)
                arcTo(7.93f, 7.93f, 0f, false, false, 12f, 20f)
                curveToRelative(4.42f, 0f, 8f, -3.58f, 8f, -8f)
                horizontalLineToRelative(3f)
                lineToRelative(-4f, -4f)
                close()
                moveTo(6f, 12f)
                curveToRelative(0f, -3.31f, 2.69f, -6f, 6f, -6f)
                curveToRelative(1.01f, 0f, 1.97f, 0.25f, 2.8f, 0.7f)
                lineToRelative(1.46f, -1.46f)
                arcTo(7.93f, 7.93f, 0f, false, false, 12f, 4f)
                curveToRelative(-4.42f, 0f, -8f, 3.58f, -8f, 8f)
                horizontalLineTo(1f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Cached!!
    }

@Suppress("ObjectPropertyName")
private var _Cached: ImageVector? = null
