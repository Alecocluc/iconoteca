package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Heart24: ImageVector
    get() {
        if (_Heart24 != null) {
            return _Heart24!!
        }
        _Heart24 = ImageVector.Builder(
            name = "Heart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.82f, 5.58f)
                lineTo(12f, 6.4f)
                lineToRelative(-0.82f, -0.82f)
                arcToRelative(5.37f, 5.37f, 0f, true, false, -7.6f, 7.6f)
                lineToRelative(7.89f, 7.9f)
                curveToRelative(0.3f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineToRelative(7.9f, -7.9f)
                arcToRelative(5.38f, 5.38f, 0f, true, false, -7.61f, -7.6f)
                close()
                moveToRelative(6.55f, 6.54f)
                lineTo(12f, 19.48f)
                lineToRelative(-7.36f, -7.36f)
                arcToRelative(3.87f, 3.87f, 0f, true, true, 5.48f, -5.48f)
                lineTo(11.47f, 8f)
                curveToRelative(0.3f, 0.3f, 0.79f, 0.29f, 1.08f, -0.02f)
                lineToRelative(1.33f, -1.34f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 5.49f, 5.48f)
                close()
            }
        }.build()
        return _Heart24!!
    }

@Suppress("ObjectPropertyName")
private var _Heart24: ImageVector? = null
