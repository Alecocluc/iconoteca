package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowEnterLeft24: ImageVector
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
                moveTo(21f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineToRelative(6.62f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.3f, 3.5f)
                horizontalLineTo(5.4f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.31f)
                lineToRelative(-0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-5f, -5f)
                arcToRelative(1.01f, 1.01f, 0f, false, true, -0.1f, -0.11f)
                lineToRelative(-0.07f, -0.12f)
                lineToRelative(-0.05f, -0.1f)
                lineToRelative(-0.03f, -0.11f)
                lineToRelative(-0.03f, -0.12f)
                verticalLineToRelative(-0.06f)
                lineTo(2f, 14f)
                verticalLineToRelative(-0.08f)
                lineToRelative(0.02f, -0.12f)
                lineToRelative(0.03f, -0.11f)
                lineToRelative(0.04f, -0.11f)
                lineToRelative(0.06f, -0.1f)
                lineToRelative(0.06f, -0.1f)
                lineToRelative(0.08f, -0.09f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.5f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineTo(5.4f, 13f)
                horizontalLineTo(18.5f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _ArrowEnterLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowEnterLeft24: ImageVector? = null
