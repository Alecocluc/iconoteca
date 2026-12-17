package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFit24: ImageVector
    get() {
        if (_ArrowFit24 != null) {
            return _ArrowFit24!!
        }
        _ArrowFit24 = ImageVector.Builder(
            name = "ArrowFit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.76f, 7.45f)
                curveToRelative(0.3f, 0.28f, 0.32f, 0.76f, 0.04f, 1.06f)
                lineTo(4.48f, 11f)
                horizontalLineToRelative(5.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.48f)
                lineToRelative(2.32f, 2.49f)
                arcTo(0.75f, 0.75f, 0f, true, true, 5.7f, 16f)
                lineToRelative(-3.5f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.02f)
                lineToRelative(3.5f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.04f)
                close()
                moveToRelative(10.48f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.04f, 1.06f)
                lineTo(19.52f, 11f)
                horizontalLineToRelative(-5.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.77f)
                lineToRelative(-2.32f, 2.49f)
                arcTo(0.75f, 0.75f, 0f, true, false, 18.3f, 16f)
                lineToRelative(3.5f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.02f)
                lineToRelative(-3.5f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -0.04f)
                close()
            }
        }.build()
        return _ArrowFit24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFit24: ImageVector? = null
