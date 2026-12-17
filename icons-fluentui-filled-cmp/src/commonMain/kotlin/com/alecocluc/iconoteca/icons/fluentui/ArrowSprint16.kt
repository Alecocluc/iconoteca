package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSprint16: ImageVector
    get() {
        if (_ArrowSprint16 != null) {
            return _ArrowSprint16!!
        }
        _ArrowSprint16 = ImageVector.Builder(
            name = "ArrowSprint16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.44f)
                lineToRelative(-0.22f, -0.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(0.22f, -0.22f)
                horizontalLineTo(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.05f, -5.23f)
                arcTo(3.5f, 3.5f, 0f, false, true, 11.5f, 7.5f)
                verticalLineToRelative(0.03f)
                curveToRelative(-0.27f, 0.27f, -0.43f, 0.61f, -0.48f, 0.97f)
                horizontalLineTo(9.73f)
                arcTo(2f, 2f, 0f, false, false, 8f, 5.5f)
                close()
                moveToRelative(-5.25f, 4f)
                horizontalLineToRelative(1.22f)
                curveToRelative(0.29f, 0.58f, 0.7f, 1.1f, 1.2f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _ArrowSprint16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSprint16: ImageVector? = null
