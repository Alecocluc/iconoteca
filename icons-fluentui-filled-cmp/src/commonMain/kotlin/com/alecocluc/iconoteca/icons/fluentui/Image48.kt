package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Image48: ImageVector
    get() {
        if (_Image48 != null) {
            return _Image48!!
        }
        _Image48 = ImageVector.Builder(
            name = "Image48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 1.36f, 0.43f, 2.61f, 1.17f, 3.64f)
                lineToRelative(14.36f, -14.36f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.95f, 0f)
                lineToRelative(14.35f, 14.35f)
                arcTo(6.22f, 6.22f, 0f, false, false, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(34.5f, 17.5f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(39f, 41.09f)
                lineToRelative(-14.3f, -14.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(9f, 41.1f)
                curveToRelative(0.95f, 0.58f, 2.06f, 0.91f, 3.25f, 0.91f)
                horizontalLineToRelative(23.5f)
                curveToRelative(1.2f, 0f, 2.3f, -0.33f, 3.25f, -0.91f)
                close()
            }
        }.build()
        return _Image48!!
    }

@Suppress("ObjectPropertyName")
private var _Image48: ImageVector? = null
