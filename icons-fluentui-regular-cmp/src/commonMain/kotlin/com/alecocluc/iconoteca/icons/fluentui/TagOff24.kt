package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagOff24: ImageVector
    get() {
        if (_TagOff24 != null) {
            return _TagOff24!!
        }
        _TagOff24 = ImageVector.Builder(
            name = "TagOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.94f, 8f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(16f, 17.06f)
                lineToRelative(-3.45f, 3.45f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineTo(3.5f, 16.06f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineTo(6.94f, 8f)
                close()
                moveToRelative(8f, 8f)
                lineTo(8f, 9.06f)
                lineToRelative(-3.46f, 3.48f)
                curveToRelative(-0.68f, 0.68f, -0.67f, 1.78f, 0.01f, 2.46f)
                lineToRelative(4.46f, 4.45f)
                curveToRelative(0.69f, 0.68f, 1.8f, 0.68f, 2.48f, 0f)
                lineTo(14.94f, 16f)
                close()
                moveToRelative(5.05f, -5.05f)
                lineTo(17f, 13.94f)
                lineTo(18.06f, 15f)
                lineTo(21.05f, 12f)
                curveToRelative(0.6f, -0.61f, 0.95f, -1.44f, 0.95f, -2.3f)
                verticalLineTo(4.25f)
                curveTo(22f, 3.01f, 21f, 2f, 19.75f, 2f)
                horizontalLineTo(14.3f)
                curveToRelative(-0.87f, 0f, -1.7f, 0.34f, -2.3f, 0.95f)
                lineTo(9f, 5.95f)
                lineTo(10.06f, 7f)
                lineToRelative(2.99f, -2.99f)
                curveToRelative(0.33f, -0.33f, 0.77f, -0.51f, 1.24f, -0.51f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.46f)
                curveToRelative(0f, 0.47f, -0.18f, 0.91f, -0.51f, 1.24f)
                close()
                moveTo(17f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _TagOff24!!
    }

@Suppress("ObjectPropertyName")
private var _TagOff24: ImageVector? = null
