package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUndo48: ImageVector
    get() {
        if (_ArrowUndo48 != null) {
            return _ArrowUndo48!!
        }
        _ArrowUndo48 = ImageVector.Builder(
            name = "ArrowUndo48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.8f, 9.84f)
                curveToRelative(-4.18f, -4.6f, -11.3f, -4.5f, -15.86f, 0.67f)
                lineToRelative(-0.02f, 0.02f)
                lineToRelative(-8.56f, 8.96f)
                horizontalLineToRelative(12.38f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineTo(8.2f)
                curveToRelative(-0.7f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(5.27f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(12.6f)
                lineToRelative(8.63f, -9.03f)
                curveToRelative(5.45f, -6.18f, 14.3f, -6.48f, 19.57f, -0.68f)
                curveToRelative(5.24f, 5.78f, 3.62f, 13.32f, -0.02f, 17.2f)
                lineToRelative(-8.99f, 9.18f)
                lineToRelative(-8.75f, 8.84f)
                lineToRelative(-0.26f, 0.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.76f)
                lineToRelative(0.24f, -0.25f)
                lineToRelative(8.75f, -8.83f)
                lineToRelative(8.96f, -9.15f)
                arcToRelative(10.21f, 10.21f, 0f, false, false, -0.02f, -13.8f)
                close()
            }
        }.build()
        return _ArrowUndo48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo48: ImageVector? = null
