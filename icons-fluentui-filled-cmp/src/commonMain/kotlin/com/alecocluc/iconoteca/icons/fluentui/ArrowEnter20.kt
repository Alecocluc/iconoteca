package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowEnter20: ImageVector
    get() {
        if (_ArrowEnter20 != null) {
            return _ArrowEnter20!!
        }
        _ArrowEnter20 = ImageVector.Builder(
            name = "ArrowEnter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 17.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(14f)
                arcTo(3.5f, 3.5f, 0f, false, true, 17.5f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(7.75f)
                close()
                moveToRelative(0f, -11.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, 0.04f)
                lineToRelative(3f, 3.25f)
                curveToRelative(0.27f, 0.29f, 0.27f, 0.73f, 0f, 1.02f)
                lineToRelative(-3f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.1f, -1.02f)
                lineToRelative(1.84f, -1.99f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(7.79f)
                lineToRelative(-1.84f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.04f, -1.05f)
                close()
            }
        }.build()
        return _ArrowEnter20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowEnter20: ImageVector? = null
