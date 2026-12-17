package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Option: ImageVector
    get() {
        if (_Option != null) {
            return _Option!!
        }
        _Option = ImageVector.Builder(
            name = "Option",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 184f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(160.94f)
                arcToRelative(11.94f, 11.94f, 0f, false, true, -10.73f, -6.63f)
                lineTo(98.63f, 78.21f)
                arcTo(4f, 4f, 0f, false, false, 95.06f, 76f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(95.06f)
                arcToRelative(11.94f, 11.94f, 0f, false, true, 10.73f, 6.63f)
                lineToRelative(51.58f, 103.16f)
                arcToRelative(4f, 4f, 0f, false, false, 3.57f, 2.21f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 184f)
                close()
                moveTo(152f, 76f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
            }
        }.build()
        return _Option!!
    }

@Suppress("ObjectPropertyName")
private var _Option: ImageVector? = null
