package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowEnterUp24: ImageVector
    get() {
        if (_ArrowEnterUp24 != null) {
            return _ArrowEnterUp24!!
        }
        _ArrowEnterUp24 = ImageVector.Builder(
            name = "ArrowEnterUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 21f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(12.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9f, 18.7f)
                verticalLineTo(5.4f)
                lineToRelative(-3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.31f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.11f, -0.1f)
                lineToRelative(0.12f, -0.07f)
                lineToRelative(0.1f, -0.05f)
                lineToRelative(0.11f, -0.03f)
                lineToRelative(0.12f, -0.03f)
                horizontalLineToRelative(0.06f)
                lineTo(10f, 2f)
                horizontalLineToRelative(0.08f)
                lineToRelative(0.12f, 0.02f)
                lineToRelative(0.11f, 0.03f)
                lineToRelative(0.11f, 0.04f)
                lineToRelative(0.1f, 0.06f)
                lineToRelative(0.1f, 0.06f)
                lineToRelative(0.09f, 0.08f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 1.5f)
                lineToRelative(-0.1f, -0.08f)
                lineTo(11f, 5.4f)
                verticalLineTo(18.5f)
                curveToRelative(0f, 0.78f, 0.6f, 1.42f, 1.36f, 1.5f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
            }
        }.build()
        return _ArrowEnterUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowEnterUp24: ImageVector? = null
