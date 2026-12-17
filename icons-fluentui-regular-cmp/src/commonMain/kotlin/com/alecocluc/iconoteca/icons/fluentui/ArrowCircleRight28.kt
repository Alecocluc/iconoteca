package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleRight28: ImageVector
    get() {
        if (_ArrowCircleRight28 != null) {
            return _ArrowCircleRight28!!
        }
        _ArrowCircleRight28 = ImageVector.Builder(
            name = "ArrowCircleRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.22f, 8.97f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3.22f, 3.22f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.69f)
                lineToRelative(-3.22f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(4.5f, -4.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleRight28: ImageVector? = null
