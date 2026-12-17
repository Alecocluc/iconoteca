package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tag48: ImageVector
    get() {
        if (_Tag48 != null) {
            return _Tag48!!
        }
        _Tag48 = ImageVector.Builder(
            name = "Tag48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.5f, 6f)
                curveToRelative(-1.13f, 0f, -2.21f, 0.45f, -3.01f, 1.24f)
                lineTo(7.25f, 23.48f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0f, 6.02f)
                lineTo(18.5f, 40.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 6f, 0f)
                lineToRelative(16.25f, -16.24f)
                curveToRelative(0.8f, -0.8f, 1.24f, -1.88f, 1.24f, -3f)
                verticalLineTo(10.25f)
                curveTo(42f, 7.9f, 40.1f, 6f, 37.75f, 6f)
                horizontalLineTo(26.5f)
                close()
                moveToRelative(-1.24f, 3.01f)
                curveToRelative(0.33f, -0.33f, 0.77f, -0.51f, 1.23f, -0.51f)
                horizontalLineToRelative(11.26f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(11.26f)
                curveToRelative(0f, 0.46f, -0.18f, 0.9f, -0.51f, 1.23f)
                lineTo(22.75f, 38.98f)
                curveToRelative(-0.68f, 0.69f, -1.8f, 0.69f, -2.48f, 0f)
                lineTo(9.02f, 27.73f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.48f)
                lineTo(25.26f, 9.01f)
                close()
                moveTo(33.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
        }.build()
        return _Tag48!!
    }

@Suppress("ObjectPropertyName")
private var _Tag48: ImageVector? = null
