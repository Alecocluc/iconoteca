package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForward32: ImageVector
    get() {
        if (_ArrowForward32 != null) {
            return _ArrowForward32!!
        }
        _ArrowForward32 = ImageVector.Builder(
            name = "ArrowForward32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(5.29f, 5.3f)
                horizontalLineTo(15f)
                arcTo(12f, 12f, 0f, false, false, 3f, 25f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(10.59f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(7f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-7f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowForward32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward32: ImageVector? = null
