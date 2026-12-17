package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowEnterLeft24: ImageVector
    get() {
        if (_ArrowEnterLeft24 != null) {
            return _ArrowEnterLeft24!!
        }
        _ArrowEnterLeft24 = ImageVector.Builder(
            name = "ArrowEnterLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.25f, 15f)
                horizontalLineTo(4.6f)
                lineToRelative(3.72f, 3.72f)
                curveToRelative(0.26f, 0.27f, 0.29f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.08f, -0.98f)
                lineToRelative(0.08f, -0.08f)
                lineToRelative(5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-3.72f, 3.72f)
                horizontalLineToRelative(13.66f)
                curveToRelative(1.2f, 0f, 2.17f, -0.93f, 2.25f, -2.1f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ArrowEnterLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowEnterLeft24: ImageVector? = null
