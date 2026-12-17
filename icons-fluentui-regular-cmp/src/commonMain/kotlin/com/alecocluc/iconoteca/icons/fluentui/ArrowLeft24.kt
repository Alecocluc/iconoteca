package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowLeft24: ImageVector
    get() {
        if (_ArrowLeft24 != null) {
            return _ArrowLeft24!!
        }
        _ArrowLeft24 = ImageVector.Builder(
            name = "ArrowLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.73f, 19.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.04f, -1.1f)
                lineToRelative(-6.25f, -5.95f)
                horizontalLineToRelative(14.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.52f)
                lineToRelative(6.25f, -5.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, -1.1f)
                lineToRelative(-7.42f, 7.08f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.44f)
                lineToRelative(7.42f, 7.07f)
                close()
            }
        }.build()
        return _ArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft24: ImageVector? = null
