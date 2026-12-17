package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tag24: ImageVector
    get() {
        if (_Tag24 != null) {
            return _Tag24!!
        }
        _Tag24 = ImageVector.Builder(
            name = "Tag24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.75f, 2f)
                curveTo(20.99f, 2f, 22f, 3f, 22f, 4.25f)
                verticalLineToRelative(5.46f)
                curveToRelative(0f, 0.86f, -0.34f, 1.69f, -0.95f, 2.3f)
                lineToRelative(-8.5f, 8.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineTo(3.5f, 16.06f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(8.5f, -8.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.3f, -0.96f)
                horizontalLineToRelative(5.46f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(-5.47f)
                curveToRelative(-0.46f, 0f, -0.9f, 0.18f, -1.23f, 0.51f)
                lineToRelative(-8.52f, 8.53f)
                curveToRelative(-0.67f, 0.68f, -0.66f, 1.78f, 0.02f, 2.46f)
                lineTo(9f, 19.45f)
                curveToRelative(0.68f, 0.68f, 1.8f, 0.68f, 2.48f, 0f)
                lineToRelative(8.5f, -8.5f)
                curveToRelative(0.33f, -0.33f, 0.51f, -0.77f, 0.51f, -1.24f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(17f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _Tag24!!
    }

@Suppress("ObjectPropertyName")
private var _Tag24: ImageVector? = null
