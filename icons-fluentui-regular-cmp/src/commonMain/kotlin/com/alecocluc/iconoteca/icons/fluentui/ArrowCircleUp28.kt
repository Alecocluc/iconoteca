package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleUp28: ImageVector
    get() {
        if (_ArrowCircleUp28 != null) {
            return _ArrowCircleUp28!!
        }
        _ArrowCircleUp28 = ImageVector.Builder(
            name = "ArrowCircleUp28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.97f, 13.78f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(3.22f, -3.22f)
                verticalLineToRelative(8.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-8.69f)
                lineToRelative(3.22f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.5f, 4.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                close()
                moveTo(2f, 14f)
                arcToRelative(12f, 12f, 0f, true, false, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                close()
                moveToRelative(12f, 10.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 0f, -21f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 0f, 21f)
                close()
            }
        }.build()
        return _ArrowCircleUp28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleUp28: ImageVector? = null
